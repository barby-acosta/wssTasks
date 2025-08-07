package acostaBarbara.wssTasks.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import acostaBarbara.wssTasks.domain.Task;
import acostaBarbara.wssTasks.dto.TaskDTO;


@Mapper(componentModel = "spring", uses = {})
public interface TaskMapper {

	TaskDTO taskToTaskDTO(Task task);

    List<TaskDTO> tasksToTaskDTOs(List<Task> tasks);

    Task taskDTOToTask(TaskDTO taskDTO);

    List<Task> taskDTOsToTasks(List<TaskDTO> taskDTOs);
}
