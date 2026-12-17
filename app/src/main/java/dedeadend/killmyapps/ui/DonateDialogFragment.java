package dedeadend.killmyapps.ui;

import android.Manifest;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.DialogFragment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import dedeadend.killmyapps.R;
import dedeadend.killmyapps.util.UyghurFont;

/** Shows the WeChat donation QR code; tapping the code saves it to the gallery. */
public class DonateDialogFragment extends DialogFragment {

    private static final int REQUEST_STORAGE = 4201;
    private static final String QR_FILE_PREFIX = "KillMyApps_donate_qr_";

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_donate, null, false);
        ImageView qr = view.findViewById(R.id.donate_qr);
        qr.setOnClickListener(v -> {
            v.animate().scaleX(0.96f).scaleY(0.96f).setDuration(100L).withEndAction(() ->
                    v.animate().scaleX(1f).scaleY(1f).setDuration(100L).start()
            ).start();
            saveQrCode();
        });
        return new AlertDialog.Builder(requireContext())
                .setTitle(R.string.donate)
                .setView(view)
                .setNegativeButton(R.string.close, null)
                .create();
    }

    @Override
    public void onStart() {
        super.onStart();
        UyghurFont.applyToDialog(getDialog());
    }

    private void saveQrCode() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q
                && ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_STORAGE);
            return;
        }
        saveQrToGallery();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != REQUEST_STORAGE)
            return;
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED)
            saveQrToGallery();
        else
            showToast(R.string.donate_perm_denied);
    }

    private void saveQrToGallery() {
        try {
            Drawable drawable = ResourcesCompat.getDrawable(requireContext().getResources(),
                    R.drawable.donate_wechat_qr, requireContext().getTheme());
            if (!(drawable instanceof BitmapDrawable))
                throw new IllegalStateException("QR drawable is not a bitmap");
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            String fileName = QR_FILE_PREFIX + System.currentTimeMillis() + ".png";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q)
                saveScoped(bitmap, fileName);
            else
                saveLegacy(bitmap, fileName);
            showToast(R.string.donate_qr_saved);
        } catch (Throwable ignored) {
            showToast(R.string.donate_qr_save_failed);
        }
    }

    private void saveScoped(Bitmap bitmap, String fileName) throws Exception {
        ContentValues values = new ContentValues();
        values.put(MediaStore.Images.Media.DISPLAY_NAME, fileName);
        values.put(MediaStore.Images.Media.MIME_TYPE, "image/png");
        values.put(MediaStore.Images.Media.RELATIVE_PATH,
                Environment.DIRECTORY_PICTURES + File.separator + "KillMyApps");
        values.put(MediaStore.Images.Media.IS_PENDING, 1);
        Uri uri = requireContext().getContentResolver()
                .insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
        if (uri == null)
            throw new IllegalStateException("MediaStore insert failed");
        try (OutputStream out = requireContext().getContentResolver().openOutputStream(uri)) {
            if (out == null || !bitmap.compress(Bitmap.CompressFormat.PNG, 100, out))
                throw new IllegalStateException("Cannot write QR image");
        }
        values.clear();
        values.put(MediaStore.Images.Media.IS_PENDING, 0);
        requireContext().getContentResolver().update(uri, values, null, null);
    }

    private void saveLegacy(Bitmap bitmap, String fileName) throws Exception {
        File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
                "KillMyApps");
        if (!dir.exists() && !dir.mkdirs())
            throw new IllegalStateException("Cannot create pictures directory");
        File file = new File(dir, fileName);
        try (FileOutputStream out = new FileOutputStream(file)) {
            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, out))
                throw new IllegalStateException("Cannot write QR image");
        }
        MediaScannerConnection.scanFile(requireContext(),
                new String[]{file.getAbsolutePath()}, new String[]{"image/png"}, null);
    }

    private void showToast(int resId) {
        if (getContext() == null)
            return;
        Toast.makeText(requireContext().getApplicationContext(), resId, Toast.LENGTH_LONG).show();
    }
}
