package com.example.myapplication.Day3Assignment.BuilderPattern;

public class User {
    private final String name;
    private final  int age;
    private final String email;

    private User(Builder builder)
    {
        this.name=builder.name;
        this.age=builder.age;
        this.email=builder.email;

    }

    public static class Builder
    {
        private String name;
        private int age;
        private String email;

        public Builder setName(String name)
        {
            this.name=name;
            return this;
        }

        public Builder setAge(int age)
        {
            this.age=age;
            return this;
        }

        public Builder setEmail(String email)
        {
            this.email=email;
            return this;
        }

        public User build()
        {
            return new User(this);
        }

    }
    public int getAge()
    {
        return this.age;
    }

    public String getName()
    {
        return this.name;
    }


    public String getEmail()
    {
        return this.email;
    }

    public static void main(String[] args)
    {
        User user=new User.Builder()
                .setName("Vansh")
                .setAge(23)
                .setEmail("vansh.agrahari@soti.net")
                .build();

        System.out.println(user.getEmail());
        System.out.println(user.getAge());
        System.out.println(user.getName());
    }

}
