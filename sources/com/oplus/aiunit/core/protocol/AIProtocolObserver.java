package com.oplus.aiunit.core.protocol;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.a51;
import com.oplus.aiunit.vision.ff;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.yxh;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001&B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0017J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u001a\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0019R\u000e\u0010\u000b\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/core/protocol/AIProtocolObserver;", "Landroid/database/ContentObserver;", "context", "Landroid/content/Context;", "detectName", "", "observer", "Lcom/oplus/aiunit/core/protocol/AIObserver;", "handler", "Landroid/os/Handler;", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/aiunit/core/protocol/AIObserver;Landroid/os/Handler;)V", "TAG", "getContext", "()Landroid/content/Context;", "getDetectName", "()Ljava/lang/String;", "getHandler", "()Landroid/os/Handler;", "getObserver", "()Lcom/oplus/aiunit/core/protocol/AIObserver;", "observers", "Ljava/util/concurrent/CopyOnWriteArrayList;", "subscribed", "Landroid/os/Bundle;", "add", "", "o", "newSubscribe", "s", "onChange", "selfChange", "", "uri", "Landroid/net/Uri;", "register", "subscribeEquals", TtmlNode.TAG_BODY, "unregister", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIProtocolObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIProtocolObserver.kt\ncom/oplus/aiunit/core/protocol/AIProtocolObserver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n1#2:196\n1855#3,2:197\n*S KotlinDebug\n*F\n+ 1 AIProtocolObserver.kt\ncom/oplus/aiunit/core/protocol/AIProtocolObserver\n*L\n146#1:197,2\n*E\n"})
/* loaded from: classes6.dex */
public final class AIProtocolObserver extends ContentObserver {
    public static final Companion Companion = new Companion(null);
    private static final String SETTINGS_PROTOCOL_KEY = "ai::settings::global::protocol::";
    private final String TAG;
    private final Context context;
    private final String detectName;
    private final Handler handler;
    private final AIObserver observer;
    private final CopyOnWriteArrayList<AIObserver> observers = new CopyOnWriteArrayList<>();
    private Bundle subscribed;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J \u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\u0016\u0010\u000b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0003J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J3\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\b\u0015R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/core/protocol/AIProtocolObserver$Companion;", "", "()V", "SETTINGS_PROTOCOL_KEY", "", "addShell", "str", "decode", "", "Lcom/oplus/aiunit/core/data/AIConfig;", "detectName", "encode", "configList", "getProtocolSettingsKey", "removeShell", IndexProtocol.METHOD_UPDATE, "", "context", "Landroid/content/Context;", GalleryOpenProvider.FORCE_QUERY, "", "update$aiunit_sdk_toolkits_release", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAIProtocolObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIProtocolObserver.kt\ncom/oplus/aiunit/core/protocol/AIProtocolObserver$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n1864#2,3:196\n1855#2,2:199\n*S KotlinDebug\n*F\n+ 1 AIProtocolObserver.kt\ncom/oplus/aiunit/core/protocol/AIProtocolObserver$Companion\n*L\n63#1:196,3\n100#1:199,2\n*E\n"})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String addShell(String str) {
            StringBuilder a2 = yxh.a("[", str, "].T");
            a2.append(System.currentTimeMillis());
            return a2.toString();
        }

        /* access modifiers changed from: private */
        @JvmStatic
        public final String getProtocolSettingsKey(String str) {
            return lda.b(AIProtocolObserver.SETTINGS_PROTOCOL_KEY, str);
        }

        /* access modifiers changed from: private */
        public final String removeShell(String str) {
            List list = StringsKt__StringsKt.split$default(str, new String[]{"]"}, false, 0, 6, (Object) null);
            if (!list.isEmpty()) {
                str = (String) list.get(0);
            }
            return StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null)).toString();
        }

        @JvmStatic
        public final List<AIConfig> decode(String str, String str2) {
            boolean z;
            int i;
            int i2;
            int i3;
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(str2, "str");
            if (str2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str3 : StringsKt__StringsKt.split$default(str2, new String[]{Constants.DataMigration.SPLIT_TAG}, false, 0, 6, (Object) null)) {
                List list = StringsKt__StringsKt.split$default(StringsKt__StringsJVMKt.replace$default(str3, Constants.DataMigration.SPLIT_TAG, "", false, 4, (Object) null), new String[]{"-"}, false, 0, 6, (Object) null);
                long j = 0;
                AIConfig aIConfig = new AIConfig(str, 0, 0);
                if (!list.isEmpty()) {
                    Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) ((String) list.get(0))).toString());
                    if (intOrNull != null) {
                        i3 = intOrNull.intValue();
                    } else {
                        i3 = 0;
                    }
                    aIConfig.setUnitId(i3);
                }
                if (list.size() > 1) {
                    Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) ((String) list.get(1))).toString());
                    if (longOrNull != null) {
                        j = longOrNull.longValue();
                    }
                    aIConfig.setUnitVersion(j);
                }
                if (list.size() > 2) {
                    Integer intOrNull2 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) ((String) list.get(2))).toString());
                    if (intOrNull2 != null) {
                        i2 = intOrNull2.intValue();
                    } else {
                        i2 = 0;
                    }
                    aIConfig.setMinSdk(i2);
                }
                if (list.size() > 3) {
                    Integer intOrNull3 = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) ((String) list.get(3))).toString());
                    if (intOrNull3 != null) {
                        i = intOrNull3.intValue();
                    } else {
                        i = 0;
                    }
                    aIConfig.setMinApi(i);
                    arrayList.add(aIConfig);
                }
            }
            return arrayList;
        }

        @JvmStatic
        public final String encode(List<AIConfig> list) {
            Intrinsics.checkNotNullParameter(list, "configList");
            int size = list.size();
            String str = "";
            if (size == 0) {
                return str;
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AIConfig aIConfig = (AIConfig) obj;
                StringBuilder a2 = wdo.a(str);
                a2.append(aIConfig.getUnitId());
                a2.append(Soundex.SILENT_MARKER);
                StringBuilder a3 = wdo.a(a2.toString());
                a3.append(aIConfig.getUnitVersion());
                a3.append(Soundex.SILENT_MARKER);
                StringBuilder a4 = wdo.a(a3.toString());
                a4.append(aIConfig.getMinSdk());
                a4.append(Soundex.SILENT_MARKER);
                StringBuilder a5 = wdo.a(a4.toString());
                a5.append(aIConfig.getMinApi());
                str = a5.toString();
                if (i < size - 1) {
                    str = str + ';';
                }
                i = i2;
            }
            return str;
        }

        @JvmStatic
        public final void update$aiunit_sdk_toolkits_release(Context context, String str, List<AIConfig> list, boolean z) {
            boolean z2;
            String str2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "detectName");
            Intrinsics.checkNotNullParameter(list, "configList");
            String protocolSettingsKey = getProtocolSettingsKey(str);
            ContentResolver contentResolver = context.getContentResolver();
            a51.c cVar = a51.b.b;
            String a2 = cVar.a(contentResolver, protocolSettingsKey);
            if (a2 == null || a2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str2 = "";
            } else {
                Intrinsics.checkNotNull(a2);
                str2 = removeShell(a2);
            }
            String encode = encode(list);
            if (!Intrinsics.areEqual(str2, encode) || z) {
                cVar.b(context.getContentResolver(), protocolSettingsKey, addShell(encode));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIProtocolObserver(Context context, String str, AIObserver aIObserver, Handler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(aIObserver, "observer");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.context = context;
        this.detectName = str;
        this.observer = aIObserver;
        this.handler = handler;
        this.TAG = gc7.a("AIContentObserver(", str, ')');
    }

    @JvmStatic
    public static final List<AIConfig> decode(String str, String str2) {
        return Companion.decode(str, str2);
    }

    @JvmStatic
    public static final String encode(List<AIConfig> list) {
        return Companion.encode(list);
    }

    @JvmStatic
    private static final String getProtocolSettingsKey(String str) {
        return Companion.getProtocolSettingsKey(str);
    }

    /* access modifiers changed from: private */
    public static final void unregister$lambda$1(AIProtocolObserver aIProtocolObserver) {
        Intrinsics.checkNotNullParameter(aIProtocolObserver, "this$0");
        for (AIObserver aIObserver : aIProtocolObserver.observers) {
            aIObserver.onSubscribeResult(0);
        }
    }

    @JvmStatic
    public static final void update$aiunit_sdk_toolkits_release(Context context, String str, List<AIConfig> list, boolean z) {
        Companion.update$aiunit_sdk_toolkits_release(context, str, list, z);
    }

    public final void add(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "o");
        if (!this.observers.contains(aIObserver)) {
            this.observers.add(aIObserver);
        }
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getDetectName() {
        return this.detectName;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final AIObserver getObserver() {
        return this.observer;
    }

    public final void newSubscribe(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "s");
        this.subscribed = bundle;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        String str = this.TAG;
        AILog.d(str, "onChange " + z);
    }

    public final boolean register(AIObserver aIObserver) {
        Intrinsics.checkNotNullParameter(aIObserver, "o");
        try {
            this.context.getContentResolver().registerContentObserver(Uri.withAppendedPath(a51.b.f1787a, Companion.getProtocolSettingsKey(this.detectName)), false, this);
            add(aIObserver);
            return true;
        } catch (Throwable th) {
            String str = this.TAG;
            AILog.e(str, "register observe err. " + th.getMessage());
            return false;
        }
    }

    public final boolean subscribeEquals(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, TtmlNode.TAG_BODY);
        Bundle bundle2 = this.subscribed;
        if (bundle2 != null) {
            for (String str : bundle.keySet()) {
                if (bundle2.containsKey(str)) {
                    if (!Intrinsics.areEqual(bundle2.get(str), bundle.get(str))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void unregister() {
        try {
            this.handler.post(new ff(this, 0));
            this.observers.clear();
            this.subscribed = null;
            this.context.getContentResolver().unregisterContentObserver(this);
        } catch (Throwable th) {
            String str = this.TAG;
            AILog.e(str, "unregister err. " + th.getMessage());
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        ContentResolver contentResolver = this.context.getContentResolver();
        Companion companion = Companion;
        String a2 = a51.b.b.a(contentResolver, companion.getProtocolSettingsKey(this.detectName));
        String str = this.TAG;
        AILog.d(str, "onChange " + z + ". " + a2);
        if (!(a2 == null || a2.length() == 0)) {
            String str2 = this.detectName;
            Intrinsics.checkNotNull(a2);
            List<AIConfig> decode = companion.decode(str2, companion.removeShell(a2));
            if (decode != null) {
                this.observer.onProtocolChange(this.detectName, decode);
            }
        }
    }
}
