package com.oplus.channel.client.data;

import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\b\b\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/oplus/channel/client/data/Action;", "", "shouldForceFetch", "", TrackHelper.KEY_ACTION_NAME, "", "extraParams", "", "", "(ZILjava/util/Map;)V", "getAction", "()I", "getExtraParams", "()Ljava/util/Map;", "getShouldForceFetch", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "ACTION", "Companion", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class Action {
    public static final String CLICK_ID_KEY = "click_id";
    public static final String CONFIGURATION_LIST_KEY = "configuration_list_key";
    public static final String EXPOSED_STATE_KEY = "exposed_state";
    public static final String EXPOSED_STATE_VALUE_EXPOSED = "exposed";
    public static final String EXPOSED_STATE_VALUE_HIDDEN = "hidden";
    public static final String LIFE_CIRCLE_VALUE_START = "start";
    public static final String PUBLISH_CONFIGURATION_LIST = "publish_configuration_list";
    private final int action;
    private final Map<String, String> extraParams;
    private final boolean shouldForceFetch;
    public static final Companion Companion = new Companion(null);
    public static final String LIFE_CIRCLE_KEY = "life_circle";
    public static final String LIFE_CIRCLE_VALUE_CREATE = "create";
    private static final Action ACTION_CREATE = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_CREATE)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_DESTROY = "destroy";
    private static final Action ACTION_DESTROY = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_DESTROY)), 1, null);
    private static final Action ACTION_START = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_CREATE)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_STOP = "stop";
    private static final Action ACTION_STOP = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_STOP)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_RESUME = "resume";
    private static final Action ACTION_RESUME = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_RESUME)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_PAUSE = "pause";
    private static final Action ACTION_PAUSE = new Action(false, 2, MapsKt.mapOf(TuplesKt.to(LIFE_CIRCLE_KEY, LIFE_CIRCLE_VALUE_PAUSE)), 1, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/oplus/channel/client/data/Action$ACTION;", "", "Companion", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    /* loaded from: classes7.dex */
    public @interface ACTION {
        public static final int CLICK = 1;
        public static final int CONFIGURATION_LIST = 5;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int EXPOSED_STATE = 3;
        public static final int INVALIDATE = 4;
        public static final int LIFE_CIRCLE = 2;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/channel/client/data/Action$ACTION$Companion;", "", "()V", "CLICK", "", "CONFIGURATION_LIST", "EXPOSED_STATE", "INVALIDATE", "LIFE_CIRCLE", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        /* loaded from: classes7.dex */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CLICK = 1;
            public static final int CONFIGURATION_LIST = 5;
            public static final int EXPOSED_STATE = 3;
            public static final int INVALIDATE = 4;
            public static final int LIFE_CIRCLE = 2;

            private Companion() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u000e\u0010\u0011\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0012XT¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/oplus/channel/client/data/Action$Companion;", "", "()V", "ACTION_CREATE", "Lcom/oplus/channel/client/data/Action;", "getACTION_CREATE", "()Lcom/oplus/channel/client/data/Action;", "ACTION_DESTROY", "getACTION_DESTROY", "ACTION_PAUSE", "getACTION_PAUSE", "ACTION_RESUME", "getACTION_RESUME", "ACTION_START", "getACTION_START", "ACTION_STOP", "getACTION_STOP", "CLICK_ID_KEY", "", "CONFIGURATION_LIST_KEY", "EXPOSED_STATE_KEY", "EXPOSED_STATE_VALUE_EXPOSED", "EXPOSED_STATE_VALUE_HIDDEN", "LIFE_CIRCLE_KEY", "LIFE_CIRCLE_VALUE_CREATE", "LIFE_CIRCLE_VALUE_DESTROY", "LIFE_CIRCLE_VALUE_PAUSE", "LIFE_CIRCLE_VALUE_RESUME", "LIFE_CIRCLE_VALUE_START", "LIFE_CIRCLE_VALUE_STOP", "PUBLISH_CONFIGURATION_LIST", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Action getACTION_CREATE() {
            return Action.ACTION_CREATE;
        }

        public final Action getACTION_DESTROY() {
            return Action.ACTION_DESTROY;
        }

        public final Action getACTION_PAUSE() {
            return Action.ACTION_PAUSE;
        }

        public final Action getACTION_RESUME() {
            return Action.ACTION_RESUME;
        }

        public final Action getACTION_START() {
            return Action.ACTION_START;
        }

        public final Action getACTION_STOP() {
            return Action.ACTION_STOP;
        }
    }

    public Action(boolean z, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "extraParams");
        this.shouldForceFetch = z;
        this.action = i;
        this.extraParams = map;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.oplus.channel.client.data.Action */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Action copy$default(Action action, boolean z, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = action.shouldForceFetch;
        }
        if ((i2 & 2) != 0) {
            i = action.action;
        }
        if ((i2 & 4) != 0) {
            map = action.extraParams;
        }
        return action.copy(z, i, map);
    }

    public final boolean component1() {
        return this.shouldForceFetch;
    }

    public final int component2() {
        return this.action;
    }

    public final Map<String, String> component3() {
        return this.extraParams;
    }

    public final Action copy(boolean z, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "extraParams");
        return new Action(z, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        if (this.shouldForceFetch == action.shouldForceFetch && this.action == action.action && Intrinsics.areEqual(this.extraParams, action.extraParams)) {
            return true;
        }
        return false;
    }

    public final int getAction() {
        return this.action;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final boolean getShouldForceFetch() {
        return this.shouldForceFetch;
    }

    public int hashCode() {
        boolean z = this.shouldForceFetch;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        return this.extraParams.hashCode() + l65.a(this.action, i * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Action(shouldForceFetch=");
        sb.append(this.shouldForceFetch);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", extraParams=");
        return q15.b(sb, this.extraParams, ')');
    }

    public /* synthetic */ Action(boolean z, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, i, map);
    }
}
