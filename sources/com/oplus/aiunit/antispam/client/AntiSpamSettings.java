package com.oplus.aiunit.antispam.client;

import com.oplus.aisubsystem.core.client.AiSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AntiSpamSettings.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamSettings;", "Lcom/oplus/aisubsystem/core/client/AiSettings;", "()V", "Builder", "Companion", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AntiSpamSettings extends AiSettings {
    public static final Companion Companion = new Companion(null);

    /* compiled from: AntiSpamSettings.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamSettings$Builder;", "Lcom/oplus/aisubsystem/core/client/AiSettings$SettingBuilder;", "()V", "build", "Lcom/oplus/aiunit/antispam/client/AntiSpamSettings;", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Builder extends AiSettings.SettingBuilder {
        public final AntiSpamSettings build() {
            return (AntiSpamSettings) buildSettings(AntiSpamSettings.class);
        }
    }

    /* compiled from: AntiSpamSettings.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/antispam/client/AntiSpamSettings$Companion;", "", "()V", "build", "Lcom/oplus/aiunit/antispam/client/AntiSpamSettings;", "block", "Lkotlin/Function1;", "Lcom/oplus/aiunit/antispam/client/AntiSpamSettings$Builder;", "", "Lkotlin/ExtensionFunctionType;", "aiunit.sdk.antispam_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AntiSpamSettings build(Function1<? super Builder, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "block");
            Builder builder = new Builder();
            function1.invoke(builder);
            return builder.build();
        }

        private Companion() {
        }

        @JvmStatic
        public final AntiSpamSettings build() {
            return new Builder().build();
        }
    }

    @JvmStatic
    public static final AntiSpamSettings build() {
        return Companion.build();
    }

    @JvmStatic
    public static final AntiSpamSettings build(Function1<? super Builder, Unit> function1) {
        return Companion.build(function1);
    }
}
