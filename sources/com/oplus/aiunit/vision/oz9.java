package com.oplus.aiunit.vision;

import com.oplus.log.ISimpleLog;
import com.oplus.log.Logger;
import com.oplus.log.uploader.UploadManager;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HlogChannel.kt */
/* loaded from: classes9.dex */
public final class oz9 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8281a = true;
    public Logger b;
    public ISimpleLog c;

    /* compiled from: HlogChannel.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "upload logService or LogMessageBean is null please init";
        }
    }

    /* compiled from: HlogChannel.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "upload userTraceConfigDto is null";
        }
    }

    /* compiled from: HlogChannel.kt */
    /* loaded from: classes9.dex */
    public static final class c implements UploadManager.UploaderListener {

        /* compiled from: HlogChannel.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $message;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$message = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "upload log fail " + this.$message;
            }
        }

        /* compiled from: HlogChannel.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "upload log success";
            }
        }

        @Override // com.oplus.log.uploader.UploadManager.UploaderListener
        public final void onUploaderFailed(String str) {
            Intrinsics.checkNotNullParameter(str, "message");
            kg8.s("HlogChannel", 3, null, new a(str), 4);
        }

        @Override // com.oplus.log.uploader.UploadManager.UploaderListener
        public final void onUploaderSuccess() {
            kg8.x("HlogChannel", 3, b.INSTANCE);
        }
    }

    /* compiled from: HlogChannel.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $beginTime;
        final /* synthetic */ boolean $useWifi;
        final /* synthetic */ UserTraceConfigDto $userTraceConfigDto;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(UserTraceConfigDto userTraceConfigDto, long j, boolean z) {
            super(0);
            this.$userTraceConfigDto = userTraceConfigDto;
            this.$beginTime = j;
            this.$useWifi = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "upload log businessType:gallery  userTraceConfigDto.getTraceId() = " + this.$userTraceConfigDto.getTraceId() + ", beginTime = " + this.$beginTime + ", useWifi=" + this.$useWifi;
        }
    }

    public final void a(UserTraceConfigDto userTraceConfigDto) {
        long j;
        String str;
        Logger logger = this.b;
        if (logger == null) {
            kg8.s("HlogChannel", 3, null, a.INSTANCE, 4);
        } else if (userTraceConfigDto == null) {
            kg8.s("HlogChannel", 3, null, b.INSTANCE, 4);
        } else {
            boolean z = true;
            logger.flush(true);
            Logger logger2 = this.b;
            if (logger2 != null) {
                logger2.setUploaderListener(new c());
            }
            if (userTraceConfigDto.getForce() != 1) {
                z = false;
            }
            long beginTime = userTraceConfigDto.getBeginTime();
            long endTime = userTraceConfigDto.getEndTime();
            Logger logger3 = this.b;
            if (logger3 != null) {
                str = "HlogChannel";
                j = beginTime;
                logger3.upload("gallery", String.valueOf(userTraceConfigDto.getTraceId()), beginTime, endTime, z, "");
            } else {
                str = "HlogChannel";
                j = beginTime;
            }
            kg8.x(str, 3, new d(userTraceConfigDto, j, z));
        }
    }
}
