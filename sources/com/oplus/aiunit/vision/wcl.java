package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;

/* compiled from: StorageTipsHelper.java */
/* loaded from: classes8.dex */
public final class wcl {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f11653a = false;

    /* compiled from: StorageTipsHelper.java */
    /* loaded from: classes8.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11654a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[StorageLimitHelper.Scene.values().length];
            c = iArr;
            try {
                iArr[StorageLimitHelper.Scene.CREATE_ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[StorageLimitHelper.Scene.COPY_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[StorageLimitHelper.Scene.EXPORT_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[StorageLimitHelper.State.values().length];
            b = iArr2;
            try {
                iArr2[StorageLimitHelper.State.NO_SPACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[StorageLimitHelper.State.BROKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[OplusEnvironment.StorageType.values().length];
            f11654a = iArr3;
            try {
                iArr3[OplusEnvironment.StorageType.PHONE_STORAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11654a[OplusEnvironment.StorageType.SDCARD_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static Intent a(Context context) {
        String str;
        String str2;
        boolean z = false;
        if (!bq4.d("is_region_cn", false, true) && y11.i.a()) {
            z = true;
        }
        Intent intent = new Intent();
        if (z) {
            str = (String) y11.f.b.getValue();
        } else {
            str = (String) y11.f.f12352a.getValue();
        }
        if (voe.h(context, str)) {
            if (z) {
                str2 = (String) y11.a.n.getValue();
            } else {
                str2 = (String) y11.a.m.getValue();
            }
            intent.setAction(str2);
            intent.putExtra("enter_from", context.getPackageName());
        } else {
            intent.setAction((String) y11.a.o.getValue());
        }
        return intent;
    }

    @MainThread
    public static void c(Context context, OplusEnvironment.StorageType storageType, StorageLimitHelper.State state, int i) {
        String str;
        if (!f11653a) {
            if (i == 0) {
                i = R$string.common_disk_space_not_enough;
            }
            int i2 = a.f11654a[storageType.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    str = context.getResources().getString(R$string.common_card_storage);
                } else {
                    return;
                }
            } else if (bq4.d("is_tablet", false, false)) {
                str = context.getResources().getString(R$string.common_tablet_storage);
            } else {
                str = context.getResources().getString(R$string.common_phone_storage);
            }
            int i3 = a.b[state.ordinal()];
            if (i3 == 1) {
                String string = context.getResources().getString(i, str);
                er4.a aVar = new er4.a(context);
                aVar.f8573a.setPositiveButton(R$string.common_clean_up, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(context) { // from class: com.oplus.aiunit.vision.scl

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f9850a;

                    {
                        this.f9850a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        wcl.d(this.f9850a);
                    }
                });
                aVar.f8573a.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                aVar.c = new tcl();
                aVar.j(string);
                aVar.a().k();
                f11653a = true;
            } else if (i3 == 2) {
                String string2 = context.getResources().getString(R$string.common_disk_broken, str);
                er4.a aVar2 = new er4.a(context);
                aVar2.f8573a.setNegativeButton(R$string.common_ok, (DialogInterface.OnClickListener) null);
                aVar2.j(string2);
                aVar2.c = new ucl();
                aVar2.a().k();
                f11653a = true;
            }
        }
    }

    public static void d(Context context) {
        try {
            context.startActivity(a(context));
        } catch (Exception e) {
            kg8.o("StorageHelper", "toCleanUp, start clean up failed!", e);
        }
    }

    public final void b(Context context, int i, long j, StorageLimitHelper.Scene scene) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        Activity activity = (Activity) context;
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !f11653a) {
            String A = com.oplus.gallery.standard_lib.file.utils.a.A(j, context);
            int i2 = a.c[scene.ordinal()];
            if (i2 == 1 || i2 == 2) {
                if (i > 0) {
                    str4 = context.getResources().getQuantityString(R$plurals.base_copy_not_enough_storage_item, i, Integer.valueOf(i));
                } else {
                    str4 = context.getResources().getString(R$string.base_copy_not_enough_storage);
                }
                str3 = context.getString(R$string.base_copy_storage_message, A);
            } else if (i2 != 3) {
                str2 = "";
                str = str2;
                er4.a aVar = new er4.a(context);
                aVar.f8573a.setMessage((CharSequence) str2);
                aVar.f8573a.setPositiveButton(R$string.base_copy_clean_up, (DialogInterface.OnClickListener) new zji(context, 1));
                aVar.f8573a.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
                aVar.c = new vcl(this, 0);
                aVar.j(str);
                aVar.a().k();
                f11653a = true;
            } else {
                str4 = context.getResources().getString(R$string.base_export_video_not_enough_storage_title);
                str3 = context.getString(R$string.base_export_video_storage_message, A);
            }
            str = str4;
            str2 = str3;
            er4.a aVar = new er4.a(context);
            aVar.f8573a.setMessage((CharSequence) str2);
            aVar.f8573a.setPositiveButton(R$string.base_copy_clean_up, (DialogInterface.OnClickListener) new zji(context, 1));
            aVar.f8573a.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) null);
            aVar.c = new vcl(this, 0);
            aVar.j(str);
            aVar.a().k();
            f11653a = true;
        }
    }
}
