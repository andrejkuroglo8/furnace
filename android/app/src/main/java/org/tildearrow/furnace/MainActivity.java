package org.tildearrow.furnace;

import android.content.Context;
import android.content.Intent;
import android.Manifest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;

import org.libsdl.app.SDLActivity;

public class MainActivity extends SDLActivity {
  static final int TA_FILE_REQUEST=1000;
  static final int TA_FILE_SAVE_REQUEST=1001;

  private void requestManageExternalStorage() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
        if (!Environment.isExternalStorageManager()) {
            Intent intent = new Intent();
            intent.setAction(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
            Uri uri = Uri.fromParts("package", this.getPackageName(), null);
            intent.setData(uri);
            startActivity(intent);
        }
    } else {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                1);
    }
  }

  private boolean hasManageExternalStoragePermission() {
    return Environment.isExternalStorageManager();
  }
  
  public void showFileDialog() {
    Intent picker=new Intent(Intent.ACTION_GET_CONTENT);
    picker.setType("*/*");
    picker=Intent.createChooser(picker,"test");
    startActivityForResult(picker,TA_FILE_REQUEST);
  }

  public void showSaveFileDialog() {
    Intent picker=new Intent(Intent.ACTION_CREATE_DOCUMENT);
    picker.addCategory(Intent.CATEGORY_OPENABLE);
    picker.setType("*/*");

    startActivityForResult(picker,TA_FILE_SAVE_REQUEST);
  }

  @Override protected void onActivityResult(int request, int result, Intent intent) {
    super.onActivityResult(request,result,intent);
    if (request==TA_FILE_REQUEST) {
      if (result==RESULT_OK) {
        Uri path=intent.getData();

        Context context=getApplicationContext();
        Toast toast=Toast.makeText(context,path.toString(),Toast.LENGTH_SHORT);
        toast.show();
      }
    }
  }
}
