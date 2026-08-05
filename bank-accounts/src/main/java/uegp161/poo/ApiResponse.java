package uegp161.poo;

public class ApiResponse<T> {

    private int httpCode;
    private String message;
    private T response;

    public ApiResponse() {
    }

    public ApiResponse(int httpCode, String message, T response) {
        this.httpCode = httpCode;
        this.message = message;
        this.response = response;
    }

    public int getHttpCode() {
        return httpCode;
    }

    public void setHttpCode(int httpCode) {
        this.httpCode = httpCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getResponse() {
        return response;
    }

    public void setResponse(T response) {
        this.response = response;
    }
}
