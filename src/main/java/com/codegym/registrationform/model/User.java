package com.codegym.registrationform.model;


import javax.validation.constraints.*;

public class User  {

    @NotEmpty
    private String firstName;

    @NotEmpty
    @Size(min=5, max=45)
    private String lastName;

    @Pattern(regexp = "^(\\+84|0)[0-9]{9}$")
    private String numberPhone;

    @Min(18)
    private int age;
    @NotEmpty
    @Email
    private String email;

    public User() {
    }

    public User(@NotEmpty String firstName, @NotEmpty @Size(min=5, max=45)String lastName,
                @Pattern(regexp = "^(\\+84|0)[0-9]{9}$") String numberPhone,@Min(18) int age,@NotEmpty @Email String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.numberPhone = numberPhone;
        this.age = age;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNumberPhone() {
        return numberPhone;
    }

    public void setNumberPhone(String numberPhone) {
        this.numberPhone = numberPhone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
