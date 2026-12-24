package org.example.MediaManagement.View;

import java.util.ArrayList;
import java.util.List;

public class FakeOutputWriter implements OutputWriter{
    private final List<String> messages = new ArrayList<>();

    @Override
    public void print(String message) {
       messages.add(message);
    }

    public List<String> getMessages(){
        List<String> result = new ArrayList<>(messages);
        return result;
    }
}


