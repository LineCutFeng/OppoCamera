package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
@SourceDebugExtension({"SMAP\nWatermarkStyleUserConfigLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleUserConfigLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfigLoaderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,258:1\n1#2:259\n1855#3,2:260\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleUserConfigLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/conifg/WatermarkStyleUserConfigLoaderImpl\n*L\n236#1:260,2\n*E\n"})
/* loaded from: classes9.dex */
public final class tzn {
    public static final a h = new a();
    public static volatile tzn i;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10596a = LazyKt.lazy(c.INSTANCE);
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public HashMap<String, WatermarkStyleUserConfig> c = new HashMap<>();
    public HashMap<String, WatermarkStyleUserConfig> d = new HashMap<>();
    public HashMap<String, WatermarkStyleUserConfig> e = new HashMap<>();
    public HashMap<String, WatermarkStyleUserConfig> f = new HashMap<>();
    public boolean g;

    /* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public final tzn a() {
            tzn tzn = tzn.i;
            if (tzn == null) {
                synchronized (this) {
                    tzn = tzn.i;
                    if (tzn == null) {
                        tzn = new tzn();
                        tzn.i = tzn;
                    }
                }
            }
            return tzn;
        }
    }

    /* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(OplusEnvironment.c());
            return vdo.a(sb, tt7.c, "watermark_master_camera_user_config");
        }
    }

    /* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder();
            sb.append(OplusEnvironment.c());
            return vdo.a(sb, tt7.c, "watermark_master_user_config");
        }
    }

    /* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[load] config failed, it = "));
        }
    }

    /* compiled from: WatermarkStyleUserConfigLoaderImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[save] config failed, it = "));
        }
    }

    public final void a(ArrayList arrayList, boolean z) {
        Object obj;
        HashMap<String, WatermarkStyleUserConfig> hashMap;
        HashMap<String, WatermarkStyleUserConfig> hashMap2;
        String str;
        try {
            Result.Companion companion = Result.Companion;
            kg8.c("WatermarkStyleUserConfigLoader", 3, new uzn(arrayList, z));
            if (z) {
                hashMap = this.f;
            } else {
                hashMap = this.e;
            }
            if (!hashMap.isEmpty()) {
                if (z) {
                    hashMap2 = this.d;
                } else {
                    hashMap2 = this.c;
                }
                if (!hashMap2.isEmpty()) {
                    int size = hashMap.size();
                    if (z) {
                        str = (String) this.b.getValue();
                    } else {
                        str = (String) this.f10596a.getValue();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        hashMap.remove(str2);
                        hashMap2.remove(str2);
                    }
                    if (size != hashMap.size()) {
                        tt7 tt7 = new tt7(str);
                        if (tt7.e() && tt7.q()) {
                            FileOutputStream fileOutputStream = new FileOutputStream(tt7.toString());
                            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
                            objectOutputStream.writeObject(hashMap2);
                            objectOutputStream.flush();
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(objectOutputStream, null);
                            CloseableKt.closeFinally(fileOutputStream, null);
                        }
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            kg8.s("WatermarkStyleUserConfigLoader", 3, null, new vzn(arrayList, z, r8), 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashMap<java.lang.String, com.oplus.gallery.framework.abilities.watermark.conifg.WatermarkStyleUserConfig>, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final void b(boolean z) {
        Object obj;
        tt7 tt7;
        HashMap hashMap;
        if (z) {
            this.f.clear();
        } else {
            this.e.clear();
        }
        Throwable th = null;
        try {
            Result.Companion companion = Result.Companion;
            if (z) {
                tt7 = new tt7((String) this.b.getValue());
            } else {
                tt7 = new tt7((String) this.f10596a.getValue());
            }
            if (tt7.e() && tt7.q()) {
                FileInputStream fileInputStream = new FileInputStream(tt7.toString());
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    Object readObject = objectInputStream.readObject();
                    if (readObject instanceof HashMap) {
                        hashMap = (HashMap) readObject;
                    } else {
                        hashMap = th;
                    }
                    if (hashMap != 0) {
                        if (z) {
                            this.f = hashMap;
                            this.d = new HashMap<>((Map<? extends String, ? extends WatermarkStyleUserConfig>) hashMap);
                        } else {
                            this.e = hashMap;
                            this.c = new HashMap<>((Map<? extends String, ? extends WatermarkStyleUserConfig>) hashMap);
                        }
                        objectInputStream.close();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        CloseableKt.closeFinally(objectInputStream, th2);
                    }
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("WatermarkStyleUserConfigLoader", 3, th, new d(r5), 4);
        }
    }

    public final WatermarkStyleUserConfig c(String str, boolean z) {
        HashMap<String, WatermarkStyleUserConfig> hashMap;
        if (z) {
            hashMap = this.f;
        } else {
            hashMap = this.e;
        }
        return hashMap.get(str);
    }

    /* JADX INFO: finally extract failed */
    public final void d(String str, boolean z) {
        Object obj;
        tt7 tt7;
        HashMap<String, WatermarkStyleUserConfig> hashMap;
        Intrinsics.checkNotNullParameter(str, "styleId");
        try {
            Result.Companion companion = Result.Companion;
            if (z) {
                tt7 = new tt7((String) this.b.getValue());
            } else {
                tt7 = new tt7((String) this.f10596a.getValue());
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (!tt7.n().e() && !tt7.n().x()) {
            kg8.l("WatermarkStyleUserConfigLoader", 3, "saveUserConfig mkdirs failed", null);
        } else if (tt7.e() || tt7.b()) {
            if (z) {
                WatermarkStyleUserConfig watermarkStyleUserConfig = this.f.get(str);
                if (watermarkStyleUserConfig != null) {
                    HashMap<String, WatermarkStyleUserConfig> hashMap2 = this.d;
                    Intrinsics.checkNotNull(watermarkStyleUserConfig);
                    hashMap2.put(str, watermarkStyleUserConfig);
                }
            } else {
                WatermarkStyleUserConfig watermarkStyleUserConfig2 = this.e.get(str);
                if (watermarkStyleUserConfig2 != null) {
                    HashMap<String, WatermarkStyleUserConfig> hashMap3 = this.c;
                    Intrinsics.checkNotNull(watermarkStyleUserConfig2);
                    hashMap3.put(str, watermarkStyleUserConfig2);
                }
            }
            if (z) {
                WatermarkMasterStyle.Companion companion3 = WatermarkMasterStyle.Companion;
                if (companion3.isVideoStyle(str)) {
                    HashMap<String, WatermarkStyleUserConfig> hashMap4 = this.d;
                    WatermarkStyleUserConfig watermarkStyleUserConfig3 = new WatermarkStyleUserConfig();
                    watermarkStyleUserConfig3.setStyleId(str);
                    hashMap4.put("last_save_camera_video_style_key", watermarkStyleUserConfig3);
                } else {
                    HashMap<String, WatermarkStyleUserConfig> hashMap5 = this.d;
                    WatermarkStyleUserConfig watermarkStyleUserConfig4 = new WatermarkStyleUserConfig();
                    watermarkStyleUserConfig4.setStyleId(str);
                    hashMap5.put("last_save_camera_style_key", watermarkStyleUserConfig4);
                }
                if (companion3.isVideoStyle(str)) {
                    HashMap<String, WatermarkStyleUserConfig> hashMap6 = this.f;
                    WatermarkStyleUserConfig watermarkStyleUserConfig5 = new WatermarkStyleUserConfig();
                    watermarkStyleUserConfig5.setStyleId(str);
                    hashMap6.put("last_save_camera_video_style_key", watermarkStyleUserConfig5);
                } else {
                    HashMap<String, WatermarkStyleUserConfig> hashMap7 = this.f;
                    WatermarkStyleUserConfig watermarkStyleUserConfig6 = new WatermarkStyleUserConfig();
                    watermarkStyleUserConfig6.setStyleId(str);
                    hashMap7.put("last_save_camera_style_key", watermarkStyleUserConfig6);
                }
            } else {
                HashMap<String, WatermarkStyleUserConfig> hashMap8 = this.c;
                WatermarkStyleUserConfig watermarkStyleUserConfig7 = new WatermarkStyleUserConfig();
                watermarkStyleUserConfig7.setStyleId(str);
                hashMap8.put("last_save_style_key", watermarkStyleUserConfig7);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(tt7.toString());
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            try {
                if (z) {
                    hashMap = this.d;
                } else {
                    hashMap = this.c;
                }
                objectOutputStream.writeObject(hashMap);
                objectOutputStream.flush();
                objectOutputStream.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(objectOutputStream, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r9 = Result.m102exceptionOrNullimpl(obj);
                if (r9 != null) {
                    kg8.s("WatermarkStyleUserConfigLoader", 3, null, new e(r9), 4);
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(objectOutputStream, th2);
                    throw th3;
                }
            }
        } else {
            kg8.l("WatermarkStyleUserConfigLoader", 3, "saveUserConfig createNewFile failed", null);
        }
    }
}
