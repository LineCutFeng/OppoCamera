package com.oplus.gallery.framework.abilities.cast.protocol.dlna.os12dlna;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import com.coui.appcompat.list.COUIListView;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p25;
import com.oplus.aiunit.vision.ps7;
import com.oplus.gallery.foundation.ui.BaseUiActivity;
import com.oplus.gallery.framework.abilities.cast.R$id;
import com.oplus.gallery.framework.abilities.cast.R$layout;
import com.oplus.gallery.framework.abilities.cast.R$menu;
import com.support.appcompat.R$anim;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class DLNADeviceListActivity extends BaseUiActivity {
    public final ArrayList<String> b = new ArrayList<>();
    public int c = -1;
    public COUIListView d;

    /* loaded from: classes9.dex */
    public static class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final Context f14083a;
        public final ArrayList<String> b;
        public final int c;

        public a(Context context, int i, ArrayList arrayList) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.b = arrayList2;
            this.c = 0;
            this.f14083a = context;
            arrayList2.add((String) ps7.Y.getValue());
            arrayList2.addAll(arrayList);
            kg8.e("DLNADeviceListActivity", "DLNADeviceAdapter," + arrayList2, null);
            this.c = i;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ArrayList<String> arrayList = this.b;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i) {
            ArrayList<String> arrayList = this.b;
            if (arrayList != null) {
                return arrayList.get(i);
            }
            return null;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i) {
            return (long) i;
        }

        @Override // android.widget.Adapter
        public final View getView(int i, View view, ViewGroup viewGroup) {
            ArrayList<String> arrayList = this.b;
            if (i >= arrayList.size()) {
                kg8.I("DLNADeviceListActivity", "getView, position is invalid!");
                return view;
            }
            String str = arrayList.get(i);
            if (view == null) {
                view = LayoutInflater.from(this.f14083a).inflate(R$layout.cast_dlna_before_v2101_device_item, (ViewGroup) null);
            }
            TextView textView = (TextView) view.findViewById(R$id.text);
            if (textView != null && !TextUtils.isEmpty(str)) {
                textView.setText(str);
            }
            RadioButton radioButton = (RadioButton) view.findViewById(R$id.check);
            if (radioButton != null) {
                if (this.c == i) {
                    radioButton.setChecked(true);
                    radioButton.setVisibility(0);
                } else {
                    radioButton.setChecked(false);
                    radioButton.setVisibility(4);
                }
            }
            return view;
        }
    }

    public final void L(int i) {
        if (i == 2) {
            getWindow().setFlags(1024, 1024);
            return;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.flags &= -1025;
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R$anim.coui_zoom_fade_enter, R$anim.coui_push_down_exit);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        L(getResources().getConfiguration().orientation);
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.cast_dlna_before_v2101_popup_content);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        Bundle extras = getIntent().getExtras();
        ArrayList<String> arrayList = this.b;
        if (extras != null) {
            ArrayList<String> stringArrayList = extras.getStringArrayList("dlna_device_list");
            if (stringArrayList != null) {
                arrayList.addAll(stringArrayList);
            }
            this.c = extras.getInt("dlna_device_index");
            StringBuilder sb = new StringBuilder("mDeviceList:");
            sb.append(arrayList);
            sb.append(",mCurrent:");
            d3c.a(sb, this.c, "DLNADeviceListActivity", null);
        }
        int i = this.c;
        if (i < 0) {
            this.c = 0;
        } else {
            this.c = i + 1;
        }
        this.d = (COUIListView) findViewById(R$id.dlan_device_list);
        this.d.setAdapter((ListAdapter) new a(this, this.c, arrayList));
        this.d.setOnItemClickListener(new p25(this));
        L(getResources().getConfiguration().orientation);
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.cast_dialog_activity_cancel, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.action_cancel) {
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
