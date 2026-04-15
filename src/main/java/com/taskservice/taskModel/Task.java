package com.taskservice.taskModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.taskservice.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document(collection="Tasks")
@AllArgsConstructor
@NoArgsConstructor
public class Task {

    @Id
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private String assignedUserId;

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private TaskStatus status;

    private LocalDateTime deadline;
    private LocalDateTime createAt;

    private List<String> tags = new ArrayList<>();


}
