package com.cascade.dancestudio.data.remote;

import com.cascade.dancestudio.data.remote.dto.Profile;
import com.cascade.dancestudio.data.remote.dto.Studio;
import com.cascade.dancestudio.data.remote.dto.DanceClass;
import com.cascade.dancestudio.data.remote.dto.ChatMessage;
import com.cascade.dancestudio.data.remote.dto.ChatRoom;
import com.cascade.dancestudio.data.remote.dto.CalendarEvent;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Attendance;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Post;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Badge;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.UserBadge;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Skill;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.UserSkill;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.GalleryItem;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Notification;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Game;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.GameScore;
import com.cascade.dancestudio.data.remote.dto.BusinessModels.Payment;
import com.cascade.dancestudio.data.remote.dto.messenger.ChatDto;
import com.cascade.dancestudio.data.remote.dto.messenger.MessageDto;
import com.cascade.dancestudio.data.remote.dto.messenger.ChatMemberDto;
import com.cascade.dancestudio.data.remote.dto.messenger.ReactionDto;
import com.cascade.dancestudio.data.remote.dto.messenger.MediaDto;
import com.cascade.dancestudio.data.remote.dto.messenger.NotificationDto;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;


public interface DatabaseApi {

    

    @GET("rest/v1/profiles")
    Call<List<Profile>> getUsers(
        @Query("select") String select,
        @Query("studio_id") String studioId,
        @Query("role") String role
    );

    @POST("rest/v1/profiles")
    Call<Profile> createUser(
        @Body Profile user
    );

    @POST("rest/v1/profiles")
    Call<Profile> createProfile(
        @Body Profile profile
    );

    @GET("rest/v1/profiles")
    Call<List<Profile>> getUserById(
        @Query("id") String userId
    );

    @GET("rest/v1/profiles")
    Call<List<Profile>> getCurrentUserProfile(
        @Query("id") String userId
    );

    @GET("rest/v1/profiles")
    Call<List<Profile>> getProfiles(
        @Query("select") String select,
        @Query("studio_id") String studioId,
        @Query("role") String role
    );

    @GET("rest/v1/studios")
    Call<List<Studio>> getStudios();

    @POST("rest/v1/studios")
    Call<Studio> createStudio(@Body Studio studio);

    @GET("rest/v1/classes")
    Call<List<DanceClass>> getClasses(
        @Query("studio_id") String studioId,
        @Query("is_active") Boolean isActive
    );

    @GET("rest/v1/classes")
    Call<List<DanceClass>> getClassesByDate(
        @Query("studio_id") String studioId
    );

    @POST("rest/v1/classes")
    Call<DanceClass> createClass(
        @Body DanceClass classData
    );

    
    @GET("rest/v1/attendance")
    Call<List<Attendance>> getAttendance(
        @Query("class_id") String classId,
        @Query("student_id") String studentId,
        @Query("date") String date
    );

    @POST("rest/v1/attendance")
    Call<Attendance> markAttendance(
        @Body Attendance attendance
    );

    @PATCH("rest/v1/attendance?id=eq.{attendanceId}")
    Call<Attendance> updateAttendance(
        @Path("attendanceId") String attendanceId,
        @Body Attendance attendance
    );

    
    @GET("rest/v1/messages")
    Call<List<ChatMessage>> getMessages(
        @Query("room_id") String roomId,
        @Query("order") String order
    );

    @POST("rest/v1/messages")
    Call<ChatMessage> sendMessage(
        @Body ChatMessage message
    );

    
    @GET("rest/v1/chat_rooms")
    Call<List<ChatRoom>> getChatRooms(
        @Query("studio_id") String studioId
    );

    @POST("rest/v1/chat_rooms")
    Call<ChatRoom> createChatRoom(
        @Body ChatRoom chatRoom
    );

    
    @GET("rest/v1/posts")
    Call<List<Post>> getPosts(
        @Query("studio_id") String studioId,
        @Query("type") String type,
        @Query("order") String order
    );

    @POST("rest/v1/posts")
    Call<Post> createPost(
        @Body Post post
    );

    
    @GET("rest/v1/badges")
    Call<List<Badge>> getBadges(
        @Query("studio_id") String studioId,
        @Query("is_active") Boolean isActive
    );

    @GET("rest/v1/user_badges")
    Call<List<UserBadge>> getUserBadges(
        @Query("user_id") String userId
    );

    
    @GET("rest/v1/skills")
    Call<List<Skill>> getSkills(
        @Query("studio_id") String studioId,
        @Query("is_active") Boolean isActive
    );

    @GET("rest/v1/user_skills")
    Call<List<UserSkill>> getUserSkills(
        @Query("user_id") String userId
    );

    
    @GET("rest/v1/gallery")
    Call<List<GalleryItem>> getGallery(
        @Query("studio_id") String studioId,
        @Query("is_public") Boolean isPublic
    );

    @POST("rest/v1/gallery")
    Call<GalleryItem> uploadToGallery(
        @Body GalleryItem galleryItem
    );

    
    @GET("rest/v1/notifications")
    Call<List<Notification>> getNotifications(
        @Query("user_id") String userId,
        @Query("is_read") Boolean isRead,
        @Query("order") String order
    );

    @POST("rest/v1/notifications")
    Call<Notification> createNotification(
        @Body Notification notification
    );

    @PATCH("rest/v1/notifications?id=eq.{notificationId}")
    Call<Void> markNotificationRead(
        @Path("notificationId") String notificationId
    );

    
    @GET("rest/v1/games")
    Call<List<Game>> getGames(
        @Query("studio_id") String studioId,
        @Query("is_active") Boolean isActive
    );

    @POST("rest/v1/game_scores")
    Call<GameScore> submitGameScore(
        @Body GameScore gameScore
    );

    
    @GET("rest/v1/payments")
    Call<List<Payment>> getPayments(
        @Query("student_id") String studentId,
        @Query("status") String status
    );

    @GET("rest/v1/calendar_events")
    Call<List<CalendarEvent>> getCalendarEvents(
        @Query("studio_id") String studioId
    );

    @POST("rest/v1/payments")
    Call<Payment> createPayment(
        @Body Payment payment
    );
}

