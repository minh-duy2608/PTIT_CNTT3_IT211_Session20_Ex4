package btvn.it211_ss20_ex4.exception;

public class CourseNotCompletedException extends RuntimeException {

    public CourseNotCompletedException(String message) {
        super(message);
    }
}