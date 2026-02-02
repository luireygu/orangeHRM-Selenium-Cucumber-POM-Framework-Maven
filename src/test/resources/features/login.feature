@test
Feature: Login en la aplicación OrangeHRM
  @Login
  Scenario: Flujo de login exitoso
    Given el usuario está en la página de login
    When ingresa credenciales válidas
    Then debe visualizar el dashboard
  @Registro
  Scenario: Registro de usuario exitoso
    Given el usuario está autenticado
    When navega a PIM → Add Employee
    And registra un empleado con datos válidos
    Then el empleado debe crearse correctamente
  @ValidacionOK
  Scenario: Validacion de usuarios
    Given el empleado existe
    When se busca por nombre o ID
    Then debe aparecer en la tabla de resultados
  @ValidacionNotFound
  Scenario: Validacion de usuarios not Found
    Given el empleado no existe
    When se busca un empleado inexistente
    Then debe mostrarse “No Records Found"
