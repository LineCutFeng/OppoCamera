package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.track.CloudTrackType;
import java.util.HashMap;

/* compiled from: CloudTrackEvent.java */
/* loaded from: classes6.dex */
public final class kv3 {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6480a;
    public final String b;
    public final String c;
    public final boolean d;
    public final CloudTrackType e;

    public kv3(a aVar) {
        this.f6480a = aVar.f6481a;
        this.c = aVar.c;
        this.b = aVar.b;
        this.d = aVar.d;
        this.e = aVar.e;
    }

    /* compiled from: CloudTrackEvent.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap f6481a;
        public final String b;
        public final String c;
        public final boolean d;
        public CloudTrackType e;

        public a() {
            this.e = CloudTrackType.NORMAL;
            this.f6481a = new HashMap();
            this.c = "";
            this.b = "";
            this.d = false;
        }

        public final void a(Object obj, String str) {
            this.f6481a.put(str, obj);
        }

        public final void b(HashMap hashMap) {
            if (!hashMap.isEmpty()) {
                this.f6481a.putAll(hashMap);
            }
        }

        public a(String str, String str2) {
            this.e = CloudTrackType.NORMAL;
            this.c = str2;
            this.b = str;
            this.f6481a = new HashMap();
            this.d = false;
        }

        public a(String str) {
            this.e = CloudTrackType.NORMAL;
            this.c = str;
            this.b = "development";
            this.f6481a = new HashMap();
            this.d = true;
        }
    }
}
