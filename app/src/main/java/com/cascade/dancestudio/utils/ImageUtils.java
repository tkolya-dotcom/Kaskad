package com.cascade.dancestudio.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/**
 * Utility class for image processing and file operations
 */
public class ImageUtils {
    
    /**
     * Compress image to reduce file size while maintaining quality
     */
    public static Uri compressImage(Context context, Uri imageUri, int maxWidth, int maxHeight, int quality) {
        try {
            // Load bitmap
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            
            InputStream inputStream = context.getContentResolver().openInputStream(imageUri);
            if (inputStream == null) return null;
            
            BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            
            // Calculate sample size
            options.inSampleSize = calculateInSampleSize(options, maxWidth, maxHeight);
            options.inJustDecodeBounds = false;
            
            inputStream = context.getContentResolver().openInputStream(imageUri);
            if (inputStream == null) return null;
            
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            
            if (bitmap == null) return null;

            // Handle rotation
            Bitmap rotatedBitmap = handleRotation(context, imageUri, bitmap);
            
            // Compress to file
            File compressedFile = new File(context.getCacheDir(), "compressed_" + UUID.randomUUID().toString() + ".jpg");
            FileOutputStream out = new FileOutputStream(compressedFile);
            rotatedBitmap.compress(Bitmap.CompressFormat.JPEG, quality, out);
            out.close();
            
            // Clean up bitmaps
            if (rotatedBitmap != bitmap) {
                bitmap.recycle();
            }
            rotatedBitmap.recycle();
            
            return Uri.fromFile(compressedFile);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Calculate appropriate sample size for image decoding
     */
    private static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;
        
        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;
            
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        
        return inSampleSize;
    }
    
    /**
     * Handle image rotation based on EXIF data
     */
    private static Bitmap handleRotation(Context context, Uri imageUri, Bitmap bitmap) {
        try {
            InputStream inputStream = context.getContentResolver().openInputStream(imageUri);
            if (inputStream == null) return bitmap;
            
            ExifInterface exif = new ExifInterface(inputStream);
            inputStream.close();
            
            int orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);
            Matrix matrix = new Matrix();
            
            switch (orientation) {
                case ExifInterface.ORIENTATION_ROTATE_90:
                    matrix.postRotate(90f);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_180:
                    matrix.postRotate(180f);
                    break;
                case ExifInterface.ORIENTATION_ROTATE_270:
                    matrix.postRotate(270f);
                    break;
            }
            
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            
        } catch (IOException e) {
            e.printStackTrace();
            return bitmap;
        }
    }
    
    /**
     * Get image file from URI
     */
    public static File getFileFromUri(Context context, Uri uri) {
        try {
            File file = new File(context.getCacheDir(), "image_" + UUID.randomUUID().toString() + ".jpg");
            
            InputStream inputStream = context.getContentResolver().openInputStream(uri);
            if (inputStream == null) return null;
            
            FileOutputStream outputStream = new FileOutputStream(file);
            byte[] buffer = new byte[4096];
            int length;
            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }
            outputStream.close();
            inputStream.close();
            
            return file;
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Convert bitmap to base64 string
     */
    public static String bitmapToBase64(Bitmap bitmap, int quality) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return android.util.Base64.encodeToString(byteArray, android.util.Base64.DEFAULT);
    }
    
    /**
     * Convert base64 string to bitmap
     */
    public static Bitmap base64ToBitmap(String base64String) {
        try {
            byte[] decodedBytes = android.util.Base64.decode(base64String, android.util.Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * Create thumbnail from image
     */
    public static Uri createThumbnail(Context context, Uri imageUri, int thumbnailSize) {
        try {
            // Load bitmap with sampling
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            
            InputStream inputStream = context.getContentResolver().openInputStream(imageUri);
            if (inputStream == null) return null;
            
            BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            
            options.inSampleSize = calculateInSampleSize(options, thumbnailSize, thumbnailSize);
            options.inJustDecodeBounds = false;
            
            inputStream = context.getContentResolver().openInputStream(imageUri);
            if (inputStream == null) return null;
            
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            
            if (bitmap == null) return null;

            // Create thumbnail file
            File thumbnailFile = new File(context.getCacheDir(), "thumb_" + UUID.randomUUID().toString() + ".jpg");
            FileOutputStream out = new FileOutputStream(thumbnailFile);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, out);
            out.close();
            
            bitmap.recycle();
            
            return Uri.fromFile(thumbnailFile);
            
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}