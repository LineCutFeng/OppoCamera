package com.oplus.nearx.track.internal.storage.sp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.oplus.backup.sdk.common.utils.Constants;
import java.io.Serializable;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiProcessSharedPreferences.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"com/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$1$1", "Landroid/content/BroadcastReceiver;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MultiProcessSharedPreferences f15943a;

    public MultiProcessSharedPreferences$registerOnSharedPreferenceChangeListener$$inlined$synchronized$lambda$1(MultiProcessSharedPreferences multiProcessSharedPreferences) {
        this.f15943a = multiProcessSharedPreferences;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(intent, Constants.MessagerConstants.INTENT_KEY);
        String stringExtra = intent.getStringExtra("name");
        Serializable serializableExtra = intent.getSerializableExtra("value");
        if (serializableExtra != null) {
            List list = (List) serializableExtra;
            MultiProcessSharedPreferences multiProcessSharedPreferences = this.f15943a;
            if (Intrinsics.areEqual(multiProcessSharedPreferences.b, stringExtra)) {
                HashSet<SharedPreferences.OnSharedPreferenceChangeListener> hashSet = new HashSet(multiProcessSharedPreferences.b().keySet());
                int size = list.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        String str = (String) list.get(size);
                        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : hashSet) {
                            onSharedPreferenceChangeListener.onSharedPreferenceChanged(multiProcessSharedPreferences, str);
                        }
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        }
    }
}
