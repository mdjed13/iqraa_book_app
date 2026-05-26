package com.example.commerce;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AlertDialog;

public class DialogHelper {

    public static void showConfirmDialog(Context context, String title, String message, Runnable onConfirm) {
        // Following the components from your slide: Title, Message, Buttons
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(title);
        builder.setMessage(message);

        builder.setPositiveButton("Confirm", (dialog, which) -> {
            onConfirm.run(); // Execute the action passed in
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.show();
    }
}