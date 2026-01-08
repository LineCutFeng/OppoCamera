package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.widget.Toast;
import com.oplus.aiunit.vision.kad;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: MtpContext.java */
/* loaded from: classes8.dex */
public final class lad implements kad.b {
    public static final Uri f = Uri.parse("content://com.oplus.gallery.database.provider.gallery/mtp");

    /* renamed from: a  reason: collision with root package name */
    public final b f6682a;
    public final Context b;
    public kad c;
    public boolean d = false;
    public volatile boolean e = false;

    /* compiled from: MtpContext.java */
    /* loaded from: classes8.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6683a;

        static {
            int[] iArr = new int[MediaObject.ImportPosition.values().length];
            f6683a = iArr;
            try {
                iArr[MediaObject.ImportPosition.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6683a[MediaObject.ImportPosition.ONLY_ONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6683a[MediaObject.ImportPosition.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: MtpContext.java */
    /* loaded from: classes8.dex */
    public static final class b implements MediaScannerConnection.MediaScannerConnectionClient {
        public final MediaScannerConnection b;
        public boolean c;
        public boolean e;

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<String> f6684a = new ArrayList<>();
        public final Object d = new Object();

        public b(Context context) {
            this.b = new MediaScannerConnection(context, this);
        }

        @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
        public final void onMediaScannerConnected() {
            kg8.d("MtpContext", "onMediaScannerConnected");
            synchronized (this.d) {
                this.c = true;
                if (!this.f6684a.isEmpty()) {
                    Iterator<String> it = this.f6684a.iterator();
                    while (it.hasNext()) {
                        this.b.scanFile(it.next(), null);
                    }
                    this.f6684a.clear();
                }
            }
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public final void onScanCompleted(String str, Uri uri) {
            synchronized (this.d) {
                kg8.d("MtpContext", "onScanCompleted, uri = " + uri + ", mHasOneScanned = " + this.e);
                this.e = true;
                this.d.notify();
            }
        }
    }

    public lad(Context context) {
        this.b = context;
        this.f6682a = new b(context);
    }

    @Override // com.oplus.aiunit.vision.kad.b
    public final void a() {
        this.e = true;
        d();
        Toast.makeText(this.b, R$string.model_camera_connected, 0).show();
    }

    @Override // com.oplus.aiunit.vision.kad.b
    public final void b() {
        this.e = false;
        d();
        Toast.makeText(this.b, R$string.model_camera_disconnected, 0).show();
    }

    public final synchronized kad c() {
        if (this.c == null) {
            kad kad = new kad(this.b);
            this.c = kad;
            if (this.d) {
                synchronized (kad.b) {
                    if (!kad.b.contains(this)) {
                        kad.b.add(this);
                    }
                }
            }
        }
        return this.c;
    }

    public final void d() {
        if (this.e) {
            qi8.d("MtpContext - notifyDirty");
            this.b.getContentResolver().notifyChange(f, null);
            qi8.g();
        }
    }
}
