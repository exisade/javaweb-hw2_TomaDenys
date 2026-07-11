package com.example.db;

import com.example.db.model.Client;
import com.example.db.model.ClientProjectCount;
import com.example.db.model.MaxProjectCountClient;
import com.example.db.model.PositionAverageSalary;
import com.example.db.model.Project;
import com.example.db.model.ProjectWithoutWorkers;
import com.example.db.model.Worker;
import com.example.db.util.SqlFileReader;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    private static final String FIND_ALL_CLIENTS_SQL = "sql/select/find_all_clients.sql";
    private static final String FIND_ALL_PROJECTS_SQL = "sql/select/find_all_projects.sql";
    private static final String FIND_MAX_PROJECTS_CLIENT_SQL = "sql/select/find_max_projects_client.sql";
    private static final String FIND_WORKERS_BY_PROJECT_SQL = "sql/select/find_workers_by_project.sql";
    private static final String FIND_AVERAGE_SALARY_BY_POSITION_SQL = "sql/select/find_average_salary_by_position.sql";
    private static final String FIND_PROJECTS_WITHOUT_WORKERS_SQL = "sql/select/find_projects_without_workers.sql";
    private static final String FIND_CLIENT_PROJECT_COUNTS_SQL = "sql/select/find_client_project_counts.sql";

    private final Connection connection;

    public DatabaseQueryService() {
        this.connection = Database.getInstance().getConnection();
    }

    public List<Client> findAllClients() {
        List<Client> clients = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_ALL_CLIENTS_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                clients.add(new Client(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch clients", e);
        }
        return clients;
    }

    public List<Project> findAllProjects() {
        List<Project> projects = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_ALL_PROJECTS_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                projects.add(new Project(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("client_name"),
                        resultSet.getDate("start_date").toLocalDate(),
                        resultSet.getDate("end_date") != null ? resultSet.getDate("end_date").toLocalDate() : null));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch projects", e);
        }
        return projects;
    }

    public List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> result = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_MAX_PROJECTS_CLIENT_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                result.add(new MaxProjectCountClient(
                        resultSet.getString("client_name"),
                        resultSet.getInt("project_count")));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch client with the most projects", e);
        }
        return result;
    }

    public List<Worker> findWorkersByProject(int projectId) {
        List<Worker> workers = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_WORKERS_BY_PROJECT_SQL);
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, projectId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    workers.add(new Worker(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("position"),
                            resultSet.getBigDecimal("salary")));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch workers for project " + projectId, e);
        }
        return workers;
    }

    public List<PositionAverageSalary> findAverageSalaryByPosition() {
        List<PositionAverageSalary> result = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_AVERAGE_SALARY_BY_POSITION_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                result.add(new PositionAverageSalary(
                        resultSet.getString("position"),
                        resultSet.getBigDecimal("average_salary")));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch average salary by position", e);
        }
        return result;
    }

    public List<ProjectWithoutWorkers> findProjectsWithoutWorkers() {
        List<ProjectWithoutWorkers> result = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_PROJECTS_WITHOUT_WORKERS_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                result.add(new ProjectWithoutWorkers(
                        resultSet.getInt("id"),
                        resultSet.getString("name")));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch projects without workers", e);
        }
        return result;
    }

    public List<ClientProjectCount> findClientProjectCounts() {
        List<ClientProjectCount> result = new ArrayList<>();
        String sql = SqlFileReader.read(FIND_CLIENT_PROJECT_COUNTS_SQL);
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                result.add(new ClientProjectCount(
                        resultSet.getString("client_name"),
                        resultSet.getInt("project_count")));
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to fetch client project counts", e);
        }
        return result;
    }

    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();

        System.out.println("All clients:");
        queryService.findAllClients().forEach(System.out::println);

        System.out.println("\nAll projects:");
        queryService.findAllProjects().forEach(System.out::println);

        System.out.println("\nClient(s) with the most projects:");
        queryService.findMaxProjectsClient().forEach(System.out::println);

        System.out.println("\nWorkers assigned to project 1:");
        queryService.findWorkersByProject(1).forEach(System.out::println);

        System.out.println("\nAverage salary by position:");
        queryService.findAverageSalaryByPosition().forEach(System.out::println);

        System.out.println("\nProjects without workers:");
        queryService.findProjectsWithoutWorkers().forEach(System.out::println);

        System.out.println("\nProject count per client:");
        queryService.findClientProjectCounts().forEach(System.out::println);
    }
}
