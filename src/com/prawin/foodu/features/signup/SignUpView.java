package com.prawin.foodu.features.signup;


import com.prawin.foodu.data.dto.User;
import com.prawin.foodu.features.signin.SignInView;
import com.prawin.foodu.util.ConsoleInput;

import java.util.Scanner;

public class SignUpView {

    private final SignUpModel signUpModel;
    private final Scanner scanner;

    public SignUpView() {
        this.signUpModel = new SignUpModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        startSignUp();
    }

    private void startSignUp() {
        System.out.println();
        System.out.println("Create your Foodu account");


        String name = promptName();
        String email = promptEmail();
        String password = promptPassword();
        String mobile = promptMobile();
        String address = promptAddress();
        signUpModel.registerUser(name, email, password, mobile, address);

    }

    private String promptAddress() {
        while (true) {
            System.out.print("Enter your address: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateAddress(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }

    private String promptName() {
        while (true) {
            System.out.print("Enter your full name: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateName(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }

    private String promptEmail() {
        while (true) {
            System.out.print("Enter your email: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateEmail(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }

    private String promptPassword() {
        while (true) {
            System.out.print("Enter password (minimum 8 characters with letters and numbers): ");
            String input = scanner.nextLine();
            String error = signUpModel.validatePassword(input);
            if (error != null) {
                showErrorMessage(error);
                continue;
            }
            System.out.print("Confirm password: ");
            String confirm = scanner.nextLine();
            String confirmError = signUpModel.validateConfirmPassword(input, confirm);
            if (confirmError != null) {
                showErrorMessage(confirmError);
                continue;
            }
            return input;
        }
    }

    private String promptMobile() {
        while (true) {
            System.out.print("Enter your 10 digit mobile number: ");
            String input = scanner.nextLine();
            String error = signUpModel.validateMobile(input);
            if (error == null) return input.trim();
            showErrorMessage(error);
        }
    }


    void onSignUpSuccessful(User user) {
        System.out.println();
        System.out.println("Account created successfully.");
        System.out.println("Please sign in to continue.");
        new SignInView().init();
    }

    void showErrorMessage(String errorMessage) {
        System.out.println(errorMessage);
    }
}
