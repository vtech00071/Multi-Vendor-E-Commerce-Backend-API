package com.example.vendr.globalexceptionhandlers;

import com.example.vendr.Response.ErrorResponse;
import com.example.vendr.Response.Response;
import com.example.vendr.exceptions.*;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidEmailRuntimeExceptions.class)
    public ResponseEntity<Response> invalidEmailErrorHandler(InvalidEmailRuntimeExceptions invalidEmailRuntimeExceptions) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidEmailRuntimeExceptions.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    //this means whenever the exceptions is thrown catch it here and make the most of it
    @ExceptionHandler(InvalidPasswordRuntimeException.class)
    public ResponseEntity<Response> invalidPassword(InvalidPasswordRuntimeException invalidPasswordRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidPasswordRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(BlankFieldException.class)
    public ResponseEntity<Response> invalidPassword(BlankFieldException blankFieldException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(blankFieldException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(InvalidRoleException.class)
    public ResponseEntity<Response> invalidRole(InvalidRoleException invalidRoleException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidRoleException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(BlankRole.class)
    public ResponseEntity<Response> blankRole(BlankRole blankRole) {
        Response response = ErrorResponse
                .builder()
                .message(blankRole.getMessage())
                .timeStamp(LocalDateTime.now())
                .statusCode(HttpStatus.BAD_REQUEST)
                .build();


        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    //i need to fix this exception because i have discovered a bug with using it
//    @ExceptionHandler(DataIntegrityViolationException.class)
//    public ResponseEntity<Response> invalidRole() {
//
//        Response errorResponse = ErrorResponse
//                .builder()
//                .message("this username or email already exists please try again")
//                .statusCode(HttpStatus.BAD_REQUEST)
//                .timeStamp(LocalDateTime.now())
//                .build();
//        return ResponseEntity
//                .status(HttpStatus.BAD_REQUEST)
//                .body(errorResponse);
//
//    }
//

    @ExceptionHandler(UserNotVerifiedRuntimeException.class)
    public ResponseEntity<Response> invalidRole(UserNotVerifiedRuntimeException userNotVerifiedRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(userNotVerifiedRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<Response> userNotAllowedException(ForbiddenException forbiddenException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(forbiddenException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }


    @ExceptionHandler(StoreDoesNotExist.class)
    public ResponseEntity<Response> storeDoesNotExist(StoreDoesNotExist storeDoesNotExist) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(storeDoesNotExist.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }

    @ExceptionHandler(UsedOtpRuntimeException.class)
    public ResponseEntity<Response> storeDoesNotExist(UsedOtpRuntimeException usedOtpRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(usedOtpRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }

    @ExceptionHandler(ExpiredOtpRuntimeException.class)
    public ResponseEntity<Response> storeDoesNotExist(ExpiredOtpRuntimeException expiredOtpRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(expiredOtpRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }


    @ExceptionHandler(UserNameAlreadyExists.class)
    public ResponseEntity<Response> invalidEmailErrorHandler(UserNameAlreadyExists userNameAlreadyExists) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(userNameAlreadyExists.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(InvalidCredentialsRuntimeException.class)
    public ResponseEntity<Response> invalidCredential(InvalidCredentialsRuntimeException invalidCredentialsRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidCredentialsRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }


    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Response> expiredSession() {
        Response errorResponse = ErrorResponse
                .builder()
                .message("Session expired. Please log in again.")
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }


    @ExceptionHandler(OrderAlreadyCancelledRuntimeException.class)
    public ResponseEntity<Response> orderAlreadyCancelled(
            OrderAlreadyCancelledRuntimeException exception
    ) {
        Response errorResponse = ErrorResponse.builder()
                .message(exception.getMessage())
                .statusCode(HttpStatus.CONFLICT)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errorResponse);
    }

    @ExceptionHandler(UserLocationAlreadyExistsException.class)
    public ResponseEntity<Response> userLocationAlreadyExists(
            UserLocationAlreadyExistsException exception
    ) {
        Response errorResponse = ErrorResponse.builder()
                .message(exception.getMessage())
                .statusCode(HttpStatus.CONFLICT)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(errorResponse);
    }

    @ExceptionHandler(UserLocationNotFoundException.class)
    public ResponseEntity<Response> userLocationNotFound(
            UserLocationNotFoundException exception
    ) {
        Response errorResponse = ErrorResponse.builder()
                .message(exception.getMessage())
                .statusCode(HttpStatus.NOT_FOUND)
                .timeStamp(LocalDateTime.now())
                .build();

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(errorResponse);
    }

    @ExceptionHandler(MaxAdminLimitExceededException.class)
    public ResponseEntity<Response> expiredSession(MaxAdminLimitExceededException maxAdminLimitExceededException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(maxAdminLimitExceededException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }


    @ExceptionHandler(NoVendorNearByRuntimeException.class)
    public ResponseEntity<Response> noVendorNearByRuntimeException(NoVendorNearByRuntimeException noVendorNearByRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(noVendorNearByRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(NoVendorAvailableRuntimeException.class)
    public ResponseEntity<Response> noVendorAvailableRuntimeException(NoVendorAvailableRuntimeException noVendorAvailableRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(noVendorAvailableRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(CategoriesDoesNotExist.class)
    public ResponseEntity<Response> categoryDoesNotExist(CategoriesDoesNotExist categoriesDoesNotExist) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(categoriesDoesNotExist.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(ProductDoesNotExistRuntimeException.class)
    public ResponseEntity<Response> productDoesNotExistRuntimeException(ProductDoesNotExistRuntimeException productDoesNotExistRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(productDoesNotExistRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }


    @ExceptionHandler(InvalidSortingRuntimeException.class)
    public ResponseEntity<Response> invalidSortingRuntimeException(InvalidSortingRuntimeException invalidSortingRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidSortingRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(InvalidRatingRuntimeException.class)
    public ResponseEntity<Response> invalidSortingRuntimeException(InvalidRatingRuntimeException invalidRatingRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(invalidRatingRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }


//

    @ExceptionHandler(EmptyCartRuntimeException.class)
    public ResponseEntity<Response> emptyCartRuntimeException(EmptyCartRuntimeException emptyCartRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(emptyCartRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }
    @ExceptionHandler(ShippedOrderRuntimeException.class)
    public ResponseEntity<Response> shippedOrderRuntimeException(ShippedOrderRuntimeException shippedOrderRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(shippedOrderRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(DeliveredOrderRuntimeException.class)
    public ResponseEntity<Response> deliveredOrderRuntimeException(DeliveredOrderRuntimeException deliveredOrderRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(deliveredOrderRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(DisabledProductRuntimeException.class)
    public ResponseEntity<Response> disabledProductRuntimeException(DisabledProductRuntimeException disabledProductRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(disabledProductRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(NotPurchasedRuntimeException.class)
    public ResponseEntity<Response> notPurchasedRuntimeException(NotPurchasedRuntimeException notPurchasedRuntimeException) {
        Response errorResponse = ErrorResponse
                .builder()
                .message(notPurchasedRuntimeException.getMessage())
                .statusCode(HttpStatus.BAD_REQUEST)
                .timeStamp(LocalDateTime.now())
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> invalidFieldException(MethodArgumentNotValidException invalidField) {
        Map<String, String> errors = new HashMap<>();
        invalidField.getBindingResult().getFieldErrors().forEach(f -> errors.put(
                        f.getField(), f.getDefaultMessage()
                )
        );
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errors);
    }


}
