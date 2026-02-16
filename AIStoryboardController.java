package com.example.aistoryboard;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AIStoryboardController {

    @PostMapping("/generate-script")
    public ResponseEntity<Map<String, String>> generateScript(
            @RequestBody Map<String, String> request) {

        Map<String, String> response = new HashMap<>();

        try {
            String prompt = request.get("prompt");
            String characters = request.get("characters");

            if (prompt == null || prompt.isEmpty()) {
                response.put("error", "Prompt cannot be empty.");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            if (characters == null || characters.isEmpty()) {
                response.put("error", "Characters cannot be empty.");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            String[] characterArray = characters.split(",");
            String firstCharacter = characterArray.length > 0 ? characterArray[0].trim() : "Character1";
            String secondCharacter = characterArray.length > 1 ? characterArray[1].trim() : "Character2";

            String generatedScript =
                    "TITLE: AI Generated Scene\n\n" +
                    "CHARACTERS: " + characters + "\n\n" +
                    "SCENE:\n" + prompt + "\n\n" +
                    "DIALOGUE:\n" +
                    firstCharacter + ": Something feels strange tonight.\n" +
                    secondCharacter + ": Yes... something big is about to happen.\n\n" +
                    "END SCENE";

            response.put("script", generatedScript);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            response.put("error", "Internal server error.");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
