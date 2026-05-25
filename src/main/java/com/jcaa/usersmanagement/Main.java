package com.jcaa.usersmanagement;

import java.util.Scanner;
import java.util.logging.Logger;

import com.jcaa.usersmanagement.infrastructure.config.DependencyContainer;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.UserManagementCli;
import com.jcaa.usersmanagement.infrastructure.entrypoint.desktop.cli.io.ConsoleIO;


public final class Main {

  private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

  public static void main(final String[] args) {
    LOGGER.info("Starting Users Management System...");
    final DependencyContainer container = buildContainer();
    runCli(container);
  }

  private static DependencyContainer buildContainer() {
    return new DependencyContainer();
  }

  private static void runCli(final DependencyContainer container) {
    try (final Scanner scanner = new Scanner(System.in)) {
      buildCli(container, scanner).start();
    }
  }

  private static UserManagementCli buildCli(
      final DependencyContainer container, final Scanner scanner) {
    return new UserManagementCli(container.userController(), new ConsoleIO(scanner, System.out));
  }
}