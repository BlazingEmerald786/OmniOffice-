
package com.omnioffice.studio;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int PICK_FILE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 40, 32, 24);
        root.setBackgroundColor(0xFFF5F7FA);

        TextView title = new TextView(this);
        title.setText("OmniOffice");
        title.setTextSize(30);
        title.setTextColor(0xFF173B70);
        title.setGravity(Gravity.CENTER_VERTICAL);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your files. Your workspace.");
        subtitle.setTextSize(15);
        subtitle.setPadding(0, 8, 0, 28);
        root.addView(subtitle);

        addButton(root, "Browse files", this::openFiles);
        addButton(root, "Recent files", this::openFiles);
        addButton(root, "Documents", this::openFiles);
        addButton(root, "Images", this::openFiles);
        addButton(root, "Downloads", this::openFiles);

        setContentView(root);
    }

    private void addButton(LinearLayout root, String label,
                           View.OnClickListener listener) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setOnClickListener(listener);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
        params.bottomMargin = 12;
        root.addView(button, params);
    }

    private void openFiles() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("*/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);

        try {
            startActivityForResult(intent, PICK_FILE);
        } catch (Exception e) {
            Toast.makeText(this, "File picker unavailable",
                Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode,
                                    Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_FILE && resultCode == RESULT_OK
                && data != null) {
            Uri uri = data.getData();
            Toast.makeText(this, "File selected: " + uri.getLastPathSegment(),
                Toast.LENGTH_LONG).show();
        }
    }
}
