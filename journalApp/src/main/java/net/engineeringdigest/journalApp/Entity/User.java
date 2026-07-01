package net.engineeringdigest.journalApp.Entity;


import lombok.Data;
import lombok.NonNull;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Document(collection ="Users") //map this entire thing as mongodb collection
@Data
public class User {

    @Id
    private ObjectId id;

    @NonNull
    @Indexed(unique=true)
    private String username;
    @NonNull
    private String password;
    @DBRef
    private List<JournalEntryEntity> journalEntries=new ArrayList<>();
    private List<String> roles;



}
