package btvn.it211_ss20_ex4.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressDTO {

    private Integer totalLessonsCompleted;

    private List<String> completedCourseTitles;
}