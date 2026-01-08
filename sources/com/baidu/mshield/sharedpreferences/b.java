package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.b.c.a;
import com.baidu.mshield.utility.g;
import java.util.Set;

/* compiled from: SharedPreferencesEditorWarpper.java */
/* loaded from: classes.dex */
public class b implements SharedPreferences.Editor {

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences.Editor f978a;
    public Context b;
    public int c;
    public String d;
    public boolean e;
    public String f;

    public b(Context context, SharedPreferences.Editor editor, String str, boolean z, int i, String str2) {
        this.b = context;
        this.f978a = editor;
        this.c = i;
        this.d = str;
        this.e = z;
        this.f = str2;
    }

    public final Bundle a(Bundle bundle) {
        try {
            a.b("SPT callProviderPut:" + bundle);
            bundle.putString("pref_name", this.d);
            if (!this.e) {
                return g.a(this.b, "CallPreferences", bundle);
            }
            if (TextUtils.isEmpty(this.f)) {
                return g.a(this.b, "CallPreferences", bundle);
            }
            return g.a(this.b, "CallPreferences", bundle, this.f);
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        SharedPreferences.Editor editor;
        if (this.c != 1) {
            return;
        }
        if ((!this.e || TextUtils.isEmpty(this.f)) && (editor = this.f978a) != null) {
            editor.apply();
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        throw new RuntimeException("This editor not allow to call clear.");
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        SharedPreferences.Editor editor;
        if (this.c != 1 || ((this.e && !TextUtils.isEmpty(this.f)) || (editor = this.f978a) == null)) {
            return true;
        }
        return editor.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        try {
            if (this.c != 1 || (this.e && !TextUtils.isEmpty(this.f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putBoolean");
                bundle.putString("key", str);
                bundle.putBoolean("value", z);
                a(bundle);
            } else if (this.f978a == null) {
                return this;
            } else {
                a.b("SPT putBoolean:put by mBase");
                SharedPreferences.Editor editor = this.f978a;
                if (editor != null) {
                    editor.putBoolean(str, z);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f) {
        try {
            if (this.c != 1 || (this.e && !TextUtils.isEmpty(this.f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putFloat");
                bundle.putString("key", str);
                bundle.putFloat("value", f);
                a(bundle);
            } else if (this.f978a == null) {
                return this;
            } else {
                a.b("SPT putFloat:put by mBase");
                SharedPreferences.Editor editor = this.f978a;
                if (editor != null) {
                    editor.putFloat(str, f);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i) {
        try {
            if (this.c != 1 || (this.e && !TextUtils.isEmpty(this.f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putInt");
                bundle.putString("key", str);
                bundle.putInt("value", i);
                a(bundle);
            } else if (this.f978a == null) {
                return this;
            } else {
                a.b("SPT putInt:put by mBase");
                SharedPreferences.Editor editor = this.f978a;
                if (editor != null) {
                    editor.putInt(str, i);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j) {
        try {
            if (this.c != 1 || (this.e && !TextUtils.isEmpty(this.f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putLong");
                bundle.putString("key", str);
                bundle.putLong("value", j);
                a(bundle);
            } else if (this.f978a == null) {
                return this;
            } else {
                a.b("SPT putLong:put by mBase");
                SharedPreferences.Editor editor = this.f978a;
                if (editor != null) {
                    editor.putLong(str, j);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.c != 1 || (this.e && !TextUtils.isEmpty(this.f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putString");
                bundle.putString("key", str);
                bundle.putString("value", str2);
                a(bundle);
            } else if (this.f978a == null) {
                return this;
            } else {
                a.b("SPT putString:put by mBase");
                SharedPreferences.Editor editor = this.f978a;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
        }
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        throw new RuntimeException("This editor not allow to call putStringSet.");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        throw new RuntimeException("This editor not allow to call remove.");
    }
}
