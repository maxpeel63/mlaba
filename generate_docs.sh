#!/bin/bash

# --- Конфигурация ---
API_SPEC="api-specification/openapi.yaml"
CODEGEN_OUTPUT_DIR="server"
# --- Конец Конфигурации ---

# Workaround: Получаем путь в формате Windows (C:/Users/...) для надежного монтирования Docker в Git Bash
LOCAL_PATH=$(pwd -W)

echo "--- 1. ГЕНЕРАЦИЯ C4-МОДЕЛИ (Инструкция) ---"

# Инструкция по генерации/визуализации диаграмм
echo "Модель C4 (workspace.json) генерируется TaskManagerModel.java."
echo "Для визуализации диаграмм (Context, Containers, Components) запустите Structurizr Lite:"
echo "docker run -it --rm -p 8080:8080 -v \"$(pwd)\":/usr/local/structurizr structurizr/lite"

echo ""
echo "--- 2. ГЕНЕРАЦИЯ КОДА СЕРВЕРА (OpenAPI Generator) ---"

# Проверка наличия спецификации
if [ ! -f "${API_SPEC}" ]; then
    echo "Ошибка: OpenAPI спецификация не найдена по пути ${API_SPEC}."
    exit 1
fi

echo "Генерация кода сервера Python Flask из ${API_SPEC}..."

# Удаляем предыдущий сгенерированный код для чистоты
rm -rf ${CODEGEN_OUTPUT_DIR}

# Используем переменную $LOCAL_PATH (Windows-style) для надежного монтирования
docker run --rm -v "${LOCAL_PATH}:/local" openapitools/openapi-generator-cli generate \
    -i "/local/${API_SPEC}" \
    -g python-flask \
    -o "/local/${CODEGEN_OUTPUT_DIR}"

if [ $? -eq 0 ]; then
    echo "Код сервера успешно сгенерирован в папке ${CODEGEN_OUTPUT_DIR}."
else
    echo "Ошибка генерации кода OpenAPI! Проверьте, запущен ли Docker."
    exit 1
fi

echo ""
echo "--- АВТОМАТИЗАЦИЯ ЗАВЕРШЕНА ---"