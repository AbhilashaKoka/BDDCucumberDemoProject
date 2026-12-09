package seleniumUITest.dataProvider;

import com.google.gson.Gson;
import seleniumUITest.manager.FileReaderManager;
import seleniumUITest.testDataClass.PracticeFormsDetails;
import seleniumUITest.testDataClass.TextBoxDetails;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class JsonDataReader {
private final String TextBoxFilePath;//configs//TextBoxData.json";
    {
        try {
            TextBoxFilePath = System.getProperty("user.dir")+ FileReaderManager.getInstance().getConfigFileReader().getTestDataResourcePath()+"TextBoxData.json";
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
  private final String PracticalFormsDetailsFilePath;
 {
        try {
            PracticalFormsDetailsFilePath = System.getProperty("user.dir")+FileReaderManager.getInstance().getConfigFileReader().getTestDataResourcePath()+"PracticeFormData.json";
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
private final List<TextBoxDetails>  textBoxDetails;
private final List<PracticeFormsDetails> practiceFormsDetails;


    public JsonDataReader() {
        textBoxDetails=getTextBoxDetails();
        practiceFormsDetails=getPracticeFormsDetails();
    }


    private List<TextBoxDetails> getTextBoxDetails() {
        Gson gson = new Gson();
        try {
            assert TextBoxFilePath != null;
            try (BufferedReader bufferedReader = new BufferedReader(new FileReader(TextBoxFilePath))) {
                TextBoxDetails[] Details = gson.fromJson(bufferedReader, TextBoxDetails[].class);
                return Arrays.asList(Details);
            }
        } catch (IOException ignore) {
        }
        return List.of();
    }

    private List<PracticeFormsDetails> getPracticeFormsDetails(){
        Gson gson = new Gson();
        try {
            assert PracticalFormsDetailsFilePath != null;
            try (BufferedReader bufferedReader = new BufferedReader(new FileReader(PracticalFormsDetailsFilePath))) {
                PracticeFormsDetails[] Details = gson.fromJson(bufferedReader, PracticeFormsDetails[].class);
                return Arrays.asList(Details);
            }
        } catch (IOException ignore) {
        }
        return List.of();
    }


        public final TextBoxDetails getTextBoxDetailsByUserName(String userName){
            return textBoxDetails.stream().filter(x->x.getUsername().equalsIgnoreCase(userName)).findAny().get();
        }


        public final PracticeFormsDetails getPracticeFormDetailsByFirstName(String firstName){
        return practiceFormsDetails.stream().filter(x->x.getFirstName().equalsIgnoreCase(firstName)).findAny().get();
        }
    }


