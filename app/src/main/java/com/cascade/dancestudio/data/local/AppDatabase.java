package com.cascade.dancestudio.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;

/**
 * Room database for local message caching
 */
@Database(entities = {MessageEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    public abstract MessageDao messageDao();
}
