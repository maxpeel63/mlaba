package structurizr;

import com.structurizr.Workspace;
import com.structurizr.api.StructurizrClient;
import com.structurizr.model.*;
import com.structurizr.view.*;
import com.structurizr.util.WorkspaceUtils;
import java.io.File;

public class TaskManagerModel {

    public static void main(String[] args) throws Exception {
        // 1. Создание рабочей области (Workspace)
        Workspace workspace = new Workspace("Task Manager System", "Модель системы управления задачами");
        Model model = workspace.getModel();

        // 2. Создание элементов Уровня 1 (Context)
        Person user = model.addPerson("Пользователь", "Пользователь системы управления задачами.");
        SoftwareSystem taskManagerSystem = model.addSoftwareSystem("Task Manager System", "Система для управления задачами и отслеживания их статуса.");

        // Внешние системы (из Этапа 1)
        SoftwareSystem emailSystem = model.addSoftwareSystem("Email System", "Внешний сервис отправки уведомлений.");

        user.uses(taskManagerSystem, "Использует для управления задачами");
        taskManagerSystem.uses(emailSystem, "Отправляет уведомления через");

        // 3. Создание элементов Уровня 2 (Containers)
        Container webApp = taskManagerSystem.addContainer("Web Application", "Предоставляет GUI для пользователей.", "React/Angular");
        Container backendApi = taskManagerSystem.addContainer("Backend API", "Обеспечивает функционал управления задачами.", "Java/Spring Boot");
        Container database = taskManagerSystem.addContainer("Database", "Хранит данные о пользователях и задачах.", "PostgreSQL");

        user.uses(webApp, "Взаимодействует с", "HTTPS");
        webApp.uses(backendApi, "Делает API вызовы к", "JSON/HTTPS");
        backendApi.uses(database, "Читает и пишет в", "JDBC");
        backendApi.uses(emailSystem, "Отправляет email через", "SMTP");

        // 4. Создание элементов Уровня 3 (Components)
        Component userService = backendApi.addComponent("UserService", "Управляет профилями пользователей.", "Spring Service");
        Component taskService = backendApi.addComponent("TaskService", "Управляет задачами (создание, обновление).", "Spring Service");

        // Связи компонентов
        webApp.uses(userService, "Использует");
        webApp.uses(taskService, "Использует");

        taskService.uses(database, "Сохраняет задачи в");
        userService.uses(database, "Сохраняет пользователей в");
        // TaskService может использовать UserService для проверки прав, если нужно
        taskService.uses(userService, "Проверяет назначение пользователя");

        // 5. Настройка Представлений (Views)
        ViewSet views = workspace.getViews();

        // View 1: System Context
        SystemContextView contextView = views.createSystemContextView(taskManagerSystem, "SystemContext", "Диаграмма системного контекста.");
        contextView.addAllSoftwareSystems();
        contextView.addAllPeople();

        // View 2: Containers
        ContainerView containerView = views.createContainerView(taskManagerSystem, "Containers", "Диаграмма контейнеров.");
        containerView.addAllPeople();
        containerView.addAllSoftwareSystems();
        containerView.addAllContainers();

        // View 3: Components (для Backend API)
        ComponentView componentView = views.createComponentView(backendApi, "Components", "Диаграмма компонентов Backend API.");
        componentView.addAllContainers();
        componentView.addAllComponents();

        // Стилизация (опционально)
        Styles styles = views.getConfiguration().getStyles();
        styles.addElementStyle(Tags.SOFTWARE_SYSTEM).background("#1168bd").color("#ffffff");
        styles.addElementStyle(Tags.PERSON).background("#08427b").color("#ffffff").shape(Shape.Person);
        styles.addElementStyle(Tags.CONTAINER).background("#438dd5").color("#ffffff");
        styles.addElementStyle(Tags.COMPONENT).background("#85bbf0").color("#000000");

        // 6. Сохранение результата в JSON (или DSL) для Structurizr Lite
        // Файл workspace.json будет создан в корне проекта
        File file = new File("workspace.json");
        WorkspaceUtils.saveWorkspaceToJson(workspace, file);
        System.out.println("Модель сохранена в файл: " + file.getAbsolutePath());
    }
}