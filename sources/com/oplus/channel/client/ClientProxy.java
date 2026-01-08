package com.oplus.channel.client;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.b41;
import com.oplus.aiunit.vision.hc3;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.ls;
import com.oplus.aiunit.vision.n2n;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.yxh;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.data.CommandClient;
import com.oplus.channel.client.utils.ClientDI;
import com.oplus.channel.client.utils.Constants;
import com.oplus.channel.client.utils.LogUtil;
import com.oplus.channel.client.utils.WorkHandler;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.FilenameUtils;

@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002*\u0001\u0016\u0018\u0000 N2\u00020\u0001:\u0003MNOB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J&\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030$2\u0006\u0010%\u001a\u00020&H\u0016JF\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2&\u0010)\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010&0*j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010&`+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030-H\u0002J\u0006\u0010.\u001a\u00020/J\u0010\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0003H\u0002J\u001c\u00102\u001a\b\u0012\u0004\u0012\u00020!0$2\f\u00103\u001a\b\u0012\u0004\u0012\u00020!0$H\u0002J\n\u00104\u001a\u0004\u0018\u000105H\u0002J\u0010\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109J\u0014\u0010:\u001a\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020!0$J\u001a\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010&H\u0002J\u001a\u0010>\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010&H\u0002J\u0010\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u00020!H\u0002J\u0010\u0010A\u001a\u00020/2\u0006\u0010@\u001a\u00020!H\u0002J\u0010\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020\u0003H\u0002J\u0006\u0010D\u001a\u00020/J\b\u0010E\u001a\u000207H\u0002J,\u0010F\u001a\b\u0012\u0004\u0012\u00020/0G2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020/0IH\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\bJ\u0010KJ\b\u0010L\u001a\u00020/H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u0004\u0018\u00010\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000bR\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001cX\u0004¢\u0006\u0002\n\u0000\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006P²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u0002²\u0006\f\u0010Q\u001a\u0004\u0018\u00010RX\u0002"}, d2 = {"Lcom/oplus/channel/client/ClientProxy;", "Lcom/oplus/channel/client/IBatchClientProxy;", "serverAuthority", "", "clientName", "iClient", "Lcom/oplus/channel/client/IClient;", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/channel/client/IClient;)V", "batchCallBackSupport", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getClientName", "()Ljava/lang/String;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "currentObserveRes", "Ljava/util/concurrent/CopyOnWriteArrayList;", "logTag", "observer", "com/oplus/channel/client/ClientProxy$observer$1", "Lcom/oplus/channel/client/ClientProxy$observer$1;", "getServerAuthority", "shouldRetryRegister", "", "uri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "actionIdentifySelector", "Lcom/oplus/channel/client/ClientProxy$ActionIdentify;", "command", "Lcom/oplus/channel/client/data/CommandClient;", "batchCallback", "callbackIds", "", "data", "", "calculateUnObserve", "needNotice", "observeMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "stopObserves", "", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "getLogHeadTag", TypedValues.AttributesType.S_TARGET, "getProcessCommands", "commandClients", "getProviderClient", "Landroid/content/ContentProviderClient;", "handlePullCommand", "Lcom/oplus/channel/client/ClientProxy$PullResult;", "result", "Landroid/os/Bundle;", "processCommandList", "processObserve", "resUri", "params", "processReplaceObserve", "processRequest", "cmd", "processRequestOnce", "processUnObserve", "observeRes", "pullAndRunCommand", Constants.METHOD_PULL_COMMAND, "runWithCatch", "Lkotlin/Result;", NotificationCompat.CATEGORY_CALL, "Lkotlin/Function0;", "runWithCatch-IoAF18A", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "tryRegisterContentObserver", "ActionIdentify", "Companion", "PullResult", "client_release", "executorService", "Ljava/util/concurrent/ExecutorService;"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class ClientProxy implements IBatchClientProxy {
    public static final String CLIENT_NAME_ASSISTANT;
    public static final String CLIENT_NAME_LAUNCHER;
    public static final Companion Companion = new Companion(null);
    public static final String TAG;
    private final AtomicBoolean batchCallBackSupport;
    private final String clientName;
    private final Lazy context$delegate;
    private final CopyOnWriteArrayList<String> currentObserveRes;
    private final IClient iClient;
    private final String logTag;
    private final ClientProxy$observer$1 observer;
    private final String serverAuthority;
    private boolean shouldRetryRegister;
    private final Uri uri;

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/oplus/channel/client/ClientProxy$ActionIdentify;", "", "type", "", "cardId", "hostId", TrackHelper.KEY_ACTION_NAME, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getCardId", "getHostId", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class ActionIdentify {
        private final String action;
        private final String cardId;
        private final String hostId;
        private final String type;

        public ActionIdentify(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(str2, "cardId");
            Intrinsics.checkNotNullParameter(str3, "hostId");
            Intrinsics.checkNotNullParameter(str4, TrackHelper.KEY_ACTION_NAME);
            this.type = str;
            this.cardId = str2;
            this.hostId = str3;
            this.action = str4;
        }

        public static /* synthetic */ ActionIdentify copy$default(ActionIdentify actionIdentify, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actionIdentify.type;
            }
            if ((i & 2) != 0) {
                str2 = actionIdentify.cardId;
            }
            if ((i & 4) != 0) {
                str3 = actionIdentify.hostId;
            }
            if ((i & 8) != 0) {
                str4 = actionIdentify.action;
            }
            return actionIdentify.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.type;
        }

        public final String component2() {
            return this.cardId;
        }

        public final String component3() {
            return this.hostId;
        }

        public final String component4() {
            return this.action;
        }

        public final ActionIdentify copy(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "type");
            Intrinsics.checkNotNullParameter(str2, "cardId");
            Intrinsics.checkNotNullParameter(str3, "hostId");
            Intrinsics.checkNotNullParameter(str4, TrackHelper.KEY_ACTION_NAME);
            return new ActionIdentify(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActionIdentify)) {
                return false;
            }
            ActionIdentify actionIdentify = (ActionIdentify) obj;
            if (Intrinsics.areEqual(this.type, actionIdentify.type) && Intrinsics.areEqual(this.cardId, actionIdentify.cardId) && Intrinsics.areEqual(this.hostId, actionIdentify.hostId) && Intrinsics.areEqual(this.action, actionIdentify.action)) {
                return true;
            }
            return false;
        }

        public final String getAction() {
            return this.action;
        }

        public final String getCardId() {
            return this.cardId;
        }

        public final String getHostId() {
            return this.hostId;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return this.action.hashCode() + nl.b(this.hostId, nl.b(this.cardId, this.type.hashCode() * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ActionIdentify(type=");
            sb.append(this.type);
            sb.append(", cardId=");
            sb.append(this.cardId);
            sb.append(", hostId=");
            sb.append(this.hostId);
            sb.append(", action=");
            return q15.a(sb, this.action, ')');
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/channel/client/ClientProxy$Companion;", "", "()V", "CLIENT_NAME_ASSISTANT", "", "CLIENT_NAME_LAUNCHER", "TAG", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/oplus/channel/client/ClientProxy$PullResult;", "", "commandClients", "", "Lcom/oplus/channel/client/data/CommandClient;", "idleState", "", "(Ljava/util/List;Z)V", "getCommandClients", "()Ljava/util/List;", "getIdleState", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class PullResult {
        private final List<CommandClient> commandClients;
        private final boolean idleState;

        public PullResult(List<CommandClient> list, boolean z) {
            Intrinsics.checkNotNullParameter(list, "commandClients");
            this.commandClients = list;
            this.idleState = z;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.channel.client.ClientProxy$PullResult */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PullResult copy$default(PullResult pullResult, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pullResult.commandClients;
            }
            if ((i & 2) != 0) {
                z = pullResult.idleState;
            }
            return pullResult.copy(list, z);
        }

        public final List<CommandClient> component1() {
            return this.commandClients;
        }

        public final boolean component2() {
            return this.idleState;
        }

        public final PullResult copy(List<CommandClient> list, boolean z) {
            Intrinsics.checkNotNullParameter(list, "commandClients");
            return new PullResult(list, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PullResult)) {
                return false;
            }
            PullResult pullResult = (PullResult) obj;
            if (Intrinsics.areEqual(this.commandClients, pullResult.commandClients) && this.idleState == pullResult.idleState) {
                return true;
            }
            return false;
        }

        public final List<CommandClient> getCommandClients() {
            return this.commandClients;
        }

        public final boolean getIdleState() {
            return this.idleState;
        }

        public int hashCode() {
            int hashCode = this.commandClients.hashCode() * 31;
            boolean z = this.idleState;
            if (z) {
                z = true;
            }
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            return hashCode + i;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PullResult(commandClients=");
            sb.append(this.commandClients);
            sb.append(", idleState=");
            return lg2.c(sb, this.idleState, ')');
        }
    }

    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ ClientProxy f13264a;
        final /* synthetic */ String b;
        final /* synthetic */ byte[] c;

        /* renamed from: com.oplus.channel.client.ClientProxy$a$a */
        /* loaded from: classes7.dex */
        public static final class C0619a extends Lambda implements Function1<byte[], Unit> {

            /* renamed from: a */
            final /* synthetic */ ClientProxy f13265a;
            final /* synthetic */ String b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0619a(ClientProxy clientProxy, String str) {
                super(1);
                this.f13265a = clientProxy;
                this.b = str;
            }

            public final void a(byte[] bArr) {
                Intrinsics.checkNotNullParameter(bArr, "result");
                ContentProviderClient providerClient = this.f13265a.getProviderClient();
                if (providerClient == null) {
                    ClientProxy clientProxy = this.f13265a;
                    String str = this.b;
                    String str2 = clientProxy.logTag;
                    StringBuilder a2 = yxh.a("processObserve resUri=", str, ", serverAuthority: ");
                    a2.append(clientProxy.getServerAuthority());
                    a2.append(", providerClient is null.");
                    LogUtil.i(str2, a2.toString());
                    return;
                }
                String clientName = this.f13265a.getClientName();
                Bundle bundle = new Bundle();
                ClientProxy clientProxy2 = this.f13265a;
                String str3 = this.b;
                String str4 = clientProxy2.logTag;
                StringBuilder a3 = yxh.a("processObserve resUri=", str3, ", size is: ");
                a3.append(bArr.length);
                LogUtil.i(str4, a3.toString());
                bundle.putString(Constants.RESULT_CALLBACK_ID, str3);
                bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr);
                providerClient.call(Constants.METHOD_CALLBACK, clientName, bundle);
                providerClient.close();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                a(bArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClientProxy clientProxy, String str, byte[] bArr) {
            super(0);
            this.f13264a = clientProxy;
            this.b = str;
            this.c = bArr;
        }

        public final void a() {
            IClient iClient = this.f13264a.iClient;
            String str = this.b;
            iClient.observe(str, this.c, new C0619a(this.f13264a, str));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ ClientProxy f13266a;
        final /* synthetic */ String b;
        final /* synthetic */ byte[] c;

        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function1<byte[], Unit> {

            /* renamed from: a */
            final /* synthetic */ ClientProxy f13267a;
            final /* synthetic */ String b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClientProxy clientProxy, String str) {
                super(1);
                this.f13267a = clientProxy;
                this.b = str;
            }

            public final void a(byte[] bArr) {
                Intrinsics.checkNotNullParameter(bArr, "result");
                ContentProviderClient providerClient = this.f13267a.getProviderClient();
                if (providerClient != null) {
                    String clientName = this.f13267a.getClientName();
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.RESULT_CALLBACK_ID, this.b);
                    bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr);
                    providerClient.call(Constants.METHOD_CALLBACK, clientName, bundle);
                    providerClient.close();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                a(bArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClientProxy clientProxy, String str, byte[] bArr) {
            super(0);
            this.f13266a = clientProxy;
            this.b = str;
            this.c = bArr;
        }

        public final void a() {
            LogUtil.i(this.f13266a.logTag, Intrinsics.stringPlus("processReplaceObserve--resUri: ", this.b));
            IClient iClient = this.f13266a.iClient;
            String str = this.b;
            iClient.replaceObserve(str, this.c, new a(this.f13266a, str));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ ClientProxy f13268a;
        final /* synthetic */ byte[] b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ClientProxy clientProxy, byte[] bArr) {
            super(0);
            this.f13268a = clientProxy;
            this.b = bArr;
        }

        public final void a() {
            this.f13268a.iClient.request(this.b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ ClientProxy f13269a;
        final /* synthetic */ CommandClient b;
        final /* synthetic */ byte[] c;

        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function1<byte[], Unit> {

            /* renamed from: a */
            final /* synthetic */ ClientProxy f13270a;
            final /* synthetic */ CommandClient b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ClientProxy clientProxy, CommandClient commandClient) {
                super(1);
                this.f13270a = clientProxy;
                this.b = commandClient;
            }

            public final void a(byte[] bArr) {
                Intrinsics.checkNotNullParameter(bArr, "result");
                ContentProviderClient providerClient = this.f13270a.getProviderClient();
                if (providerClient != null) {
                    String clientName = this.f13270a.getClientName();
                    Bundle bundle = new Bundle();
                    bundle.putString(Constants.RESULT_CALLBACK_ID, this.b.getCallbackId());
                    bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr);
                    providerClient.call(Constants.METHOD_CALLBACK, clientName, bundle);
                    providerClient.close();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
                a(bArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ClientProxy clientProxy, CommandClient commandClient, byte[] bArr) {
            super(0);
            this.f13269a = clientProxy;
            this.b = commandClient;
            this.c = bArr;
        }

        public final void a() {
            LogUtil.i(this.f13269a.logTag, Intrinsics.stringPlus("processRequestOnce: cmd=", this.b));
            this.f13269a.iClient.requestOnce(this.c, new a(this.f13269a, this.b));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes7.dex */
    public static final class e extends Lambda implements Function0<Unit> {

        /* renamed from: a */
        final /* synthetic */ ClientProxy f13271a;
        final /* synthetic */ String b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ClientProxy clientProxy, String str) {
            super(0);
            this.f13271a = clientProxy;
            this.b = str;
        }

        public final void a() {
            this.f13271a.iClient.unObserve(this.b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public ClientProxy(String str, String str2, IClient iClient) {
        Lazy<?> lazy;
        Intrinsics.checkNotNullParameter(str, "serverAuthority");
        Intrinsics.checkNotNullParameter(str2, "clientName");
        Intrinsics.checkNotNullParameter(iClient, "iClient");
        this.serverAuthority = str;
        this.clientName = str2;
        this.iClient = iClient;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy<Context>() { // from class: com.oplus.channel.client.ClientProxy$special$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public Context getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        this.context$delegate = lazy;
        this.uri = Uri.parse(UriUtils.CONTENT_PREFIX + str + "/pull/" + str2);
        this.currentObserveRes = new CopyOnWriteArrayList<>();
        this.shouldRetryRegister = true;
        this.logTag = Intrinsics.stringPlus(TAG, getLogHeadTag(str2));
        this.batchCallBackSupport = new AtomicBoolean(false);
        this.observer = new ClientProxy$observer$1(this, WorkHandler.Companion.getInstance().getHandler());
        pullAndRunCommand();
    }

    private final ActionIdentify actionIdentifySelector(CommandClient commandClient) {
        String str;
        String str2;
        int methodType = commandClient.getMethodType();
        if (methodType == 0) {
            byte[] params = commandClient.getParams();
            if (params != null) {
                return this.iClient.getRequestActionIdentify(params);
            }
        } else if (methodType == 2 || methodType == 3) {
            str2 = String.valueOf(commandClient.getMethodType());
            str = commandClient.getCallbackId();
            return new ActionIdentify(str2, str, "", "");
        }
        str2 = "";
        str = str2;
        return new ActionIdentify(str2, str, "", "");
    }

    private final boolean calculateUnObserve(boolean z, HashMap<String, byte[]> hashMap, List<String> list) {
        for (String str : this.currentObserveRes) {
            if (!hashMap.containsKey(str) && !list.contains(str)) {
                Intrinsics.checkNotNullExpressionValue(str, "it");
                processUnObserve(str);
                z = true;
            }
        }
        return z;
    }

    private final Context getContext() {
        return (Context) this.context$delegate.getValue();
    }

    private final String getLogHeadTag(String str) {
        try {
            List list = StringsKt__StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
            return (String) list.get(list.size() - 1);
        } catch (Throwable th) {
            if (vp1.c(th) != null) {
                LogUtil.d(this.logTag, Intrinsics.stringPlus("client name is ", str));
            }
            return str;
        }
    }

    private final List<CommandClient> getProcessCommands(List<CommandClient> list) {
        boolean z;
        String str = this.clientName;
        if (Intrinsics.areEqual(str, CLIENT_NAME_ASSISTANT)) {
            z = true;
        } else {
            z = Intrinsics.areEqual(str, CLIENT_NAME_LAUNCHER);
        }
        if (z) {
            LogUtil.d(this.logTag, Intrinsics.stringPlus("getProcessCommands: clientName = ", this.clientName));
            return list;
        }
        ArrayList arrayList = new ArrayList();
        List reversed = CollectionsKt.reversed(list);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : reversed) {
            ActionIdentify actionIdentifySelector = actionIdentifySelector((CommandClient) obj);
            arrayList.add(actionIdentifySelector);
            if (hashSet.add(actionIdentifySelector)) {
                arrayList2.add(obj);
            }
        }
        List<CommandClient> reversed2 = CollectionsKt.reversed(arrayList2);
        LogUtil.d(this.logTag, Intrinsics.stringPlus("getProcessCommands: detail processCommands = ", CollectionsKt.reversed(CollectionsKt.distinct(arrayList))));
        return reversed2;
    }

    public final ContentProviderClient getProviderClient() {
        ContentProviderClient contentProviderClient;
        ContentResolver contentResolver;
        IClientUserContext userContext$client_release = ClientChannel.INSTANCE.getUserContext$client_release();
        ContentProviderClient contentProviderClient2 = null;
        if (userContext$client_release == null) {
            contentProviderClient = null;
        } else {
            contentProviderClient = userContext$client_release.acquireUnstableContentProviderClient(this.serverAuthority);
        }
        if (contentProviderClient == null) {
            Context context = getContext();
            if (!(context == null || (contentResolver = context.getContentResolver()) == null)) {
                contentProviderClient2 = contentResolver.acquireUnstableContentProviderClient(this.serverAuthority);
            }
        } else {
            contentProviderClient2 = contentProviderClient;
        }
        LogUtil.d(TAG, "getProviderClient, providerClient=" + contentProviderClient2 + ", serverAuthority=" + this.serverAuthority);
        return contentProviderClient2;
    }

    private final boolean processObserve(String str, byte[] bArr) {
        Lazy<?> lazy;
        LogUtil.i(TAG, "processObserve resUri=" + str + FilenameUtils.EXTENSION_SEPARATOR);
        if (this.currentObserveRes.contains(str)) {
            return false;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientProxy$processObserve$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public ExecutorService getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        ExecutorService r0 = m71processObserve$lambda21(lazy);
        if (r0 == null) {
            return true;
        }
        r0.submit(new Runnable(str, bArr) { // from class: com.oplus.aiunit.vision.ic3
            public final /* synthetic */ String b;
            public final /* synthetic */ byte[] c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ClientProxy.m72processObserve$lambda22(ClientProxy.this, this.b, this.c);
            }
        });
        return true;
    }

    /* renamed from: processObserve$lambda-21 */
    private static final ExecutorService m71processObserve$lambda21(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* renamed from: processObserve$lambda-22 */
    public static final void m72processObserve$lambda22(ClientProxy clientProxy, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        Intrinsics.checkNotNullParameter(str, "$resUri");
        clientProxy.m82runWithCatchIoAF18A(new a(clientProxy, str, bArr));
    }

    private final void processReplaceObserve(String str, byte[] bArr) {
        Lazy<?> lazy;
        LogUtil.i(TAG, "processReplaceObserve resUri=" + str + FilenameUtils.EXTENSION_SEPARATOR);
        if (!this.currentObserveRes.contains(str)) {
            ClientDI clientDI = ClientDI.INSTANCE;
            if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
                clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
                lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientProxy$processReplaceObserve$$inlined$injectSingle$1
                    @Override // kotlin.Lazy
                    public ExecutorService getValue() {
                        return null;
                    }

                    @Override // kotlin.Lazy
                    public boolean isInitialized() {
                        return false;
                    }
                };
            } else {
                Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
                if (lazy2 != null) {
                    lazy = lazy2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
                }
            }
            ExecutorService r0 = m73processReplaceObserve$lambda23(lazy);
            if (r0 != null) {
                r0.submit(new ls(this, str, bArr));
            }
        }
    }

    /* renamed from: processReplaceObserve$lambda-23 */
    private static final ExecutorService m73processReplaceObserve$lambda23(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* renamed from: processReplaceObserve$lambda-24 */
    public static final void m74processReplaceObserve$lambda24(ClientProxy clientProxy, String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        Intrinsics.checkNotNullParameter(str, "$resUri");
        clientProxy.m82runWithCatchIoAF18A(new b(clientProxy, str, bArr));
    }

    private final void processRequest(CommandClient commandClient) {
        Lazy<?> lazy;
        byte[] params = commandClient.getParams();
        if (params == null) {
            String str = this.logTag;
            LogUtil.w(str, "processCommandList error " + commandClient + ' ');
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientProxy$processRequest$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public ExecutorService getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        ExecutorService r1 = m75processRequest$lambda27(lazy);
        if (r1 != null) {
            r1.submit(new hc3(0, this, commandClient, params));
        }
    }

    /* renamed from: processRequest$lambda-27 */
    private static final ExecutorService m75processRequest$lambda27(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* renamed from: processRequest$lambda-28 */
    public static final void m76processRequest$lambda28(ClientProxy clientProxy, CommandClient commandClient, byte[] bArr) {
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        Intrinsics.checkNotNullParameter(commandClient, "$cmd");
        LogUtil.d(clientProxy.logTag, Intrinsics.stringPlus("processRequest: cmd=", commandClient));
        clientProxy.m82runWithCatchIoAF18A(new c(clientProxy, bArr));
    }

    private final void processRequestOnce(CommandClient commandClient) {
        Lazy<?> lazy;
        byte[] params = commandClient.getParams();
        if (params == null || StringsKt.isBlank(commandClient.getCallbackId())) {
            String str = this.logTag;
            LogUtil.w(str, "processCommandList error " + commandClient + ' ');
            return;
        }
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientProxy$processRequestOnce$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public ExecutorService getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        ExecutorService r1 = m77processRequestOnce$lambda25(lazy);
        if (r1 != null) {
            r1.submit(new Runnable(commandClient, params) { // from class: com.oplus.aiunit.vision.gc3
                public final /* synthetic */ CommandClient b;
                public final /* synthetic */ byte[] c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ClientProxy.m78processRequestOnce$lambda26(ClientProxy.this, this.b, this.c);
                }
            });
        }
    }

    /* renamed from: processRequestOnce$lambda-25 */
    private static final ExecutorService m77processRequestOnce$lambda25(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* renamed from: processRequestOnce$lambda-26 */
    public static final void m78processRequestOnce$lambda26(ClientProxy clientProxy, CommandClient commandClient, byte[] bArr) {
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        Intrinsics.checkNotNullParameter(commandClient, "$cmd");
        clientProxy.m82runWithCatchIoAF18A(new d(clientProxy, commandClient, bArr));
    }

    private final void processUnObserve(String str) {
        Lazy<?> lazy;
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(ExecutorService.class).getSimpleName()) + "] are not injected");
            lazy = new Lazy<ExecutorService>() { // from class: com.oplus.channel.client.ClientProxy$processUnObserve$$inlined$injectSingle$1
                @Override // kotlin.Lazy
                public ExecutorService getValue() {
                    return null;
                }

                @Override // kotlin.Lazy
                public boolean isInitialized() {
                    return false;
                }
            };
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(ExecutorService.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        ExecutorService r0 = m79processUnObserve$lambda29(lazy);
        if (r0 != null) {
            r0.submit(new n2n(1, this, str));
        }
    }

    /* renamed from: processUnObserve$lambda-29 */
    private static final ExecutorService m79processUnObserve$lambda29(Lazy<? extends ExecutorService> lazy) {
        return (ExecutorService) lazy.getValue();
    }

    /* renamed from: processUnObserve$lambda-30 */
    public static final void m80processUnObserve$lambda30(ClientProxy clientProxy, String str) {
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        Intrinsics.checkNotNullParameter(str, "$observeRes");
        LogUtil.i(clientProxy.logTag, Intrinsics.stringPlus("processUnObserve: observeRes=", str));
        clientProxy.m82runWithCatchIoAF18A(new e(clientProxy, str));
    }

    /* renamed from: pullAndRunCommand$lambda-12 */
    public static final void m81pullAndRunCommand$lambda12(ClientProxy clientProxy) {
        PullResult pullResult;
        Intrinsics.checkNotNullParameter(clientProxy, "this$0");
        if (clientProxy.shouldRetryRegister) {
            clientProxy.tryRegisterContentObserver();
        }
        try {
            pullResult = Result.m99constructorimpl(clientProxy.pullCommand());
        } catch (Throwable th) {
            pullResult = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(pullResult);
        if (r1 != null) {
            String str = clientProxy.logTag;
            LogUtil.e(str, "pullAndRunCommand exception = " + ((Object) r1.getMessage()) + ' ');
        }
        PullResult pullResult2 = new PullResult(CollectionsKt.emptyList(), true);
        if (Result.m105isFailureimpl(pullResult)) {
            pullResult = pullResult2;
        }
        PullResult pullResult3 = (PullResult) pullResult;
        if (pullResult3.getIdleState()) {
            LogUtil.i(clientProxy.logTag, "pullAndRunCommand pullResult.idleState = true ");
            return;
        }
        List<CommandClient> commandClients = pullResult3.getCommandClients();
        LogUtil.i(clientProxy.logTag, Intrinsics.stringPlus("pullAndRunCommand commandList = ", commandClients));
        clientProxy.processCommandList(commandClients);
    }

    private final PullResult pullCommand() {
        ContentProviderClient providerClient = getProviderClient();
        if (providerClient == null) {
            LogUtil.i(this.logTag, "pullCommand with null client ");
            return new PullResult(CollectionsKt.emptyList(), false);
        }
        Bundle call = providerClient.call(Constants.METHOD_PULL_COMMAND, this.clientName, null);
        providerClient.close();
        return handlePullCommand(call);
    }

    /* renamed from: runWithCatch-IoAF18A */
    private final Object m82runWithCatchIoAF18A(Function0<Unit> function0) {
        Object obj;
        try {
            function0.invoke();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            LogUtil.e(Intrinsics.stringPlus(this.logTag, "_ERR"), Intrinsics.stringPlus("executorService has error:", r0.getMessage()));
        }
        return obj;
    }

    private final void tryRegisterContentObserver() {
        Object obj;
        ContentResolver contentResolver;
        LogUtil.d(this.logTag, "tryRegisterContentObserver");
        try {
            Context context = getContext();
            if (!(context == null || (contentResolver = context.getContentResolver()) == null)) {
                contentResolver.registerContentObserver(this.uri, false, this.observer);
            }
            this.shouldRetryRegister = false;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            LogUtil.e(this.logTag, Intrinsics.stringPlus("try registerContentObserver error ", r0.getMessage()));
            this.shouldRetryRegister = true;
        }
    }

    @Override // com.oplus.channel.client.IBatchClientProxy
    public boolean batchCallback(String str, List<String> list, byte[] bArr) {
        Boolean bool;
        ContentResolver contentResolver;
        ContentProviderClient acquireUnstableContentProviderClient;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "clientName");
        Intrinsics.checkNotNullParameter(list, "callbackIds");
        Intrinsics.checkNotNullParameter(bArr, "data");
        boolean z2 = false;
        if (!this.batchCallBackSupport.get()) {
            LogUtil.w(this.logTag, "batchCallback not batchCallBackSupport");
            return false;
        }
        String str2 = this.logTag;
        StringBuilder a2 = yxh.a("batchCallback clientName:", str, " callbackIds:");
        a2.append(CollectionsKt.toList(list));
        LogUtil.d(str2, a2.toString());
        try {
            Context context = getContext();
            Boolean bool2 = null;
            if (!(context == null || (contentResolver = context.getContentResolver()) == null || (acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(getServerAuthority())) == null)) {
                Bundle bundle = new Bundle();
                Object[] array = list.toArray(new String[0]);
                if (array != null) {
                    bundle.putStringArray(Constants.RESULT_CALLBACK_ID_LIST, (String[]) array);
                    bundle.putByteArray(Constants.RESULT_CALLBACK_DATA, bArr);
                    Bundle call = acquireUnstableContentProviderClient.call(Constants.METHOD_BATCH_CALLBACK, str, bundle);
                    if (call != null && call.getInt(Constants.BATCH_CALL_RESULT) == 0) {
                        z = true;
                        Boolean valueOf = Boolean.valueOf(z);
                        AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, null);
                        bool2 = valueOf;
                    }
                    z = false;
                    Boolean valueOf = Boolean.valueOf(z);
                    AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, null);
                    bool2 = valueOf;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            if (bool2 == null) {
                LogUtil.w(this.logTag, "batchCallback with null client");
            } else {
                z2 = bool2.booleanValue();
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z2));
        } catch (Throwable th) {
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(bool);
        if (r11 != null) {
            LogUtil.e(this.logTag, Intrinsics.stringPlus("batchCallback error ", r11.getMessage()));
        }
        Boolean bool3 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool3;
        }
        Boolean bool4 = (Boolean) bool;
        boolean booleanValue = bool4.booleanValue();
        LogUtil.d(this.logTag, "batchCallback clientName:" + str + " batchCallResult:" + booleanValue);
        return bool4.booleanValue();
    }

    public final void destroy() {
        Object obj;
        try {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            context.getContentResolver().unregisterContentObserver(this.observer);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            LogUtil.w(this.logTag, Intrinsics.stringPlus("error in destroy ", r0.getMessage()));
        }
    }

    public final String getClientName() {
        return this.clientName;
    }

    public final String getServerAuthority() {
        return this.serverAuthority;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0053 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: com.oplus.channel.client.ClientProxy */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: android.os.Parcel */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: com.oplus.channel.client.data.CommandClient$Companion */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, android.os.Parcel] */
    public final PullResult handlePullCommand(Bundle bundle) {
        boolean z;
        byte[] bArr;
        boolean z2;
        if (bundle != null && bundle.getBoolean(Constants.RESULT_BATCH_CALLBACK_SUPPORT)) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.batchCallBackSupport.get()) {
            this.batchCallBackSupport.set(z);
            LogUtil.d(TAG, Intrinsics.stringPlus("handlePullCommand batchCallBackSupport is ", Boolean.valueOf(z)));
        }
        if (bundle == null) {
            bArr = null;
        } else {
            bArr = bundle.getByteArray(Constants.RESULT_COMMAND_LIST);
        }
        if (bundle == null) {
            z2 = false;
        } else {
            z2 = bundle.getBoolean(Constants.RESULT_IDLE_STATE, false);
        }
        if (bArr == null) {
            LogUtil.w(this.logTag, "pullCommand, result.byteArray is null");
            return new PullResult(CollectionsKt.emptyList(), z2);
        }
        try {
            this = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(this, "obtain()");
            ArrayList arrayList = new ArrayList();
            try {
                this.unmarshall(bArr, 0, bArr.length);
                this.setDataPosition(0);
                if (this.readInt() == 1) {
                    int readInt = this.readInt();
                    for (int i = 0; i < readInt; i++) {
                        this.readInt();
                        int readInt2 = this.readInt();
                        this.readInt();
                        String readString = this.readString();
                        if (readString == null) {
                            readString = "";
                        }
                        this.readInt();
                        byte[] bArr2 = new byte[this.readInt()];
                        this.readByteArray(bArr2);
                        arrayList.add(new CommandClient(readInt2, readString, bArr2));
                        CommandClient.Companion.passObject(this);
                    }
                }
            } catch (Exception e2) {
                LogUtil.e(TAG, Intrinsics.stringPlus("handlePullCommand Exception : ", e2.getMessage()));
            }
            return new PullResult(arrayList, z2);
        } finally {
            this.recycle();
        }
    }

    public final void processCommandList(List<CommandClient> list) {
        Intrinsics.checkNotNullParameter(list, "commandClients");
        List<CommandClient> processCommands = getProcessCommands(list);
        HashMap<String, byte[]> hashMap = new HashMap<>();
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (CommandClient commandClient : processCommands) {
            int methodType = commandClient.getMethodType();
            if (methodType == 0) {
                processRequest(commandClient);
            } else if (methodType == 1) {
                processRequestOnce(commandClient);
            } else if (methodType == 2) {
                String callbackId = commandClient.getCallbackId();
                hashMap.put(callbackId, commandClient.getParams());
                if (processObserve(callbackId, commandClient.getParams())) {
                    z = true;
                }
            } else if (methodType == 3) {
                String callbackId2 = commandClient.getCallbackId();
                hashMap.put(callbackId2, commandClient.getParams());
                processReplaceObserve(callbackId2, commandClient.getParams());
            } else if (methodType == 4) {
                arrayList.add(commandClient.getCallbackId());
            }
        }
        boolean calculateUnObserve = calculateUnObserve(z, hashMap, arrayList);
        Set<String> keySet = hashMap.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "observeMap.keys");
        List<String> mutableList = CollectionsKt.toMutableList((Collection) keySet);
        if (calculateUnObserve) {
            this.iClient.observes(mutableList);
            this.iClient.observes(hashMap);
        }
        this.currentObserveRes.clear();
        this.currentObserveRes.addAll(mutableList);
    }

    public final void pullAndRunCommand() {
        WorkHandler.Companion.getInstance().post(new b41(this, 3));
    }
}
