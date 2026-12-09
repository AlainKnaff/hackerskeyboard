package org.pocketworkstation.pckeyboard;

import android.preference.PreferenceActivity;
public class PreferenceActivityCompat extends PreferenceActivity {

    protected void fixSystemInsets() {
	if (android.os.Build.VERSION.SDK_INT == 35) {
	    final android.widget.ListView list =
		(android.widget.ListView) findViewById(android.R.id.list);

	    if (list != null) {
		final int left = list.getPaddingLeft();
		final int top = list.getPaddingTop();
		final int right = list.getPaddingRight();
		final int bottom = list.getPaddingBottom();

		list.setOnApplyWindowInsetsListener((view, insets) -> {
			view.setPadding(
					left,
					top + insets.getSystemWindowInsetTop(),
					right,
					bottom
					);
			return insets;
		    });

		list.requestApplyInsets();
	    }
	}
    }
}
