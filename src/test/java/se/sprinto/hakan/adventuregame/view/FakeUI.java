package se.sprinto.hakan.adventuregame.view;


import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FakeUI implements UI{

    private String input;
    private Queue<String> inputs = new LinkedList<>();

    public void setInputs(List<String> inputs) {
        this.inputs.addAll(inputs);
    }

    public void setInput(String input) {
        this.input = input;
    }

    @Override
    public void showMessage(String message) {

    }

    @Override
    public String getInput(String prompt) {
        if (inputs.isEmpty()) {
            return input;
        }else {
            return inputs.poll();
        }
    }


}