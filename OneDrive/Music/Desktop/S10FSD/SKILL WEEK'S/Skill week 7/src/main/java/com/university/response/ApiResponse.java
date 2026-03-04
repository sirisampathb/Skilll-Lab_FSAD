package com.university.response;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * ApiResponse — Structured JSON Response Wrapper
 * ─────────────────────────────────────────────────────────────────────────
 * Every endpoint wraps its result in this class so that clients always
 * receive a consistent, predictable JSON structure:
 *
 * SUCCESS:
 * {
 *   "success": true,
 *   "message": "Course added successfully.",
 *   "data":    { ... course object ... }
 * }
 *
 * ERROR:
 * {
 *   "success": false,
 *   "message": "Course with ID 'CS999' not found.",
 *   "data":    null
 * }
 *
 * @param <T> type of the payload (Course, List<Course>, String, etc.)
 */
@JsonInclude(JsonInclude.Include.NON_NULL)   // omit null "data" field from JSON
public class ApiResponse<T> {

    private boolean success;
    private String  message;
    private T       data;

    // ── Constructors ─────────────────────────────────────────────────────────

    public ApiResponse() {}

    /** Success response with data payload */
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data    = data;
    }

    /** Message-only response (no data payload) */
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // ── Static Factory Helpers ───────────────────────────────────────────────

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(true, message);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message);
    }

    // ── Getters & Setters ────────────────────────────────────────────────────

    public boolean isSuccess()            { return success; }
    public void    setSuccess(boolean s)  { this.success = s; }

    public String  getMessage()           { return message; }
    public void    setMessage(String m)   { this.message = m; }

    public T       getData()              { return data; }
    public void    setData(T data)        { this.data = data; }
}
