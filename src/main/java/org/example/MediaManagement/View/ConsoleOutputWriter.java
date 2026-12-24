package org.example.MediaManagement.View;
public class ConsoleOutputWriter implements OutputWriter{
    @Override
    public void print(String message) {

        System.out.println(message);
    }

}
