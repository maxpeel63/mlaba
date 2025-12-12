import unittest

from flask import json

from openapi_server.models.task import Task  # noqa: E501
from openapi_server.models.task_creation import TaskCreation  # noqa: E501
from openapi_server.test import BaseTestCase


class TestDefaultController(BaseTestCase):
    """DefaultController integration test stubs"""

    def test_create_task(self):
        """Test case for create_task

        Создать новую задачу
        """
        task_creation = {"description":"Молоко, хлеб, яйца","id":"","assignee":{"id":0,"email":"email","username":"username"},"title":"Купить продукты","status":""}
        headers = { 
            'Accept': 'application/json',
            'Content-Type': 'application/json',
        }
        response = self.client.open(
            '/api/tasks',
            method='POST',
            headers=headers,
            data=json.dumps(task_creation),
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get_tasks(self):
        """Test case for get_tasks

        Получить список задач
        """
        headers = { 
            'Accept': 'application/json',
        }
        response = self.client.open(
            '/api/tasks',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    unittest.main()
