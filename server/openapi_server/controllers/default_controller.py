import connexion
from typing import Dict
from typing import Tuple
from typing import Union

from openapi_server.models.task import Task  # noqa: E501
from openapi_server.models.task_creation import TaskCreation  # noqa: E501
from openapi_server import util


def create_task(body):  # noqa: E501
    """Создать новую задачу

     # noqa: E501

    :param task_creation: 
    :type task_creation: dict | bytes

    :rtype: Union[Task, Tuple[Task, int], Tuple[Task, int, Dict[str, str]]
    """
    task_creation = body
    if connexion.request.is_json:
        task_creation = TaskCreation.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def get_tasks():  # noqa: E501
    """Получить список задач

     # noqa: E501


    :rtype: Union[List[Task], Tuple[List[Task], int], Tuple[List[Task], int, Dict[str, str]]
    """
    return 'do some magic!'
