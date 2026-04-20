package com.cascade.dancestudio.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

/**
 * DAO for Message entity operations
 */
@Dao
public interface MessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMessage(MessageEntity message);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertMessages(List<MessageEntity> messages);

    @Update
    void updateMessage(MessageEntity message);

    @Query("SELECT * FROM messages WHERE roomId = :roomId ORDER BY timestamp DESC LIMIT 50")
    List<MessageEntity> getMessagesForRoom(String roomId);

    @Query("SELECT * FROM messages WHERE id = :messageId")
    MessageEntity getMessageById(String messageId);

    @Query("DELETE FROM messages WHERE roomId = :roomId")
    void deleteMessagesForRoom(String roomId);

    @Query("DELETE FROM messages WHERE id = :messageId")
    void deleteMessage(String messageId);

    @Query("SELECT COUNT(*) FROM messages WHERE roomId = :roomId")
    int getMessageCountForRoom(String roomId);

    @Query("DELETE FROM messages WHERE roomId IN (SELECT roomId FROM messages GROUP BY roomId HAVING COUNT(*) > 50)")
    void enforceMessageLimit();
}
