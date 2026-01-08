package com.oplus.stdmpp.pixelatesdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.j3h;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.os.OplusBuild;
import com.oplus.stdmpp.pixelatesdk.PicPrivacyParser;
import com.oplus.stdmpp.pixelatesdk.biz.Cache;
import com.oplus.stdmpp.pixelatesdk.biz.PixelateSdkProxy;
import com.oplus.stdmpp.pixelatesdk.biz.WhiteList;
import com.oplus.stdmpp.pixelatesdk.util.LogUtil;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes11.dex */
public class PicPrivacyParser {
    private static final int OS_13_VERSION = 26;
    public static final String PHOTO_ACTIVITY_NAME = "photo";
    public static final String PHOTO_PACKAGE_NAME = "photo";
    private static final String STDPPS_FEATRUE_NAME = "com.oplus.stdsp.stdpps_enabled";
    private static final String TAG = "PicPrivacyParser";
    private static int chosenSkillVersion = 1;
    private static boolean hasInit;
    private static volatile InitResult initAsyncResult;
    private Context context;
    private f ctx;

    /* loaded from: classes11.dex */
    public interface CallBack1 {
        void onFailure(ParseException parseException);

        void onSuccess(boolean z);

        void onTimeout();
    }

    /* loaded from: classes11.dex */
    public interface CallBack2 {
        void onFailure(ParseException parseException);

        void onSuccess(ParseResult parseResult);

        void onTimeout();
    }

    /* loaded from: classes11.dex */
    public interface InitCallBack {
        void onFailure(ParseException parseException);

        void onSuccess(InitResult initResult);
    }

    /* loaded from: classes11.dex */
    public static class InitResult {
        public static final int SKILL_VERSION_1 = 1;
        public static final int SKILL_VERSION_2 = 2;
        public final int serviceVersion;
        public final int skillVersion;

        public /* synthetic */ InitResult(int i, int i2, int i3) {
            this(i, i2);
        }

        private InitResult(int i, int i2) {
            this.serviceVersion = i;
            this.skillVersion = i2;
        }
    }

    /* loaded from: classes11.dex */
    public class f {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15999a = false;
        public Bitmap b = null;
        public Bundle c = null;
        public boolean d = false;
        public String e = null;
        public ParseResult f = null;
    }

    public PicPrivacyParser() {
        this.ctx = null;
        this.context = null;
    }

    private static void checkEnvironment(Context context) {
        int oplusVersion = getOplusVersion();
        if (oplusVersion < 26) {
            LogUtil.e(TAG, "checkPicContext(): os version not support," + oplusVersion);
            throw new ParseException(10007, bic.a("Current os version is", oplusVersion));
        } else if (!AppFeatureProviderUtils.a(context.getContentResolver(), STDPPS_FEATRUE_NAME, true)) {
            LogUtil.e(TAG, "checkPicContext(): app feature not support");
            throw new ParseException(10008);
        }
    }

    private void checkPicContext(Bitmap bitmap, TrackHelper trackHelper, int i) {
        if (bitmap == null || bitmap.isRecycled()) {
            throw new ParseException(10000);
        }
        if (i == 1) {
            LogUtil.i(TAG, "checkPicContext() whiteList");
            trackHelper.add("source", TrackHelper.VALUE_SOURCE_IS_IM);
            Bundle bundle = this.ctx.c;
            if (bundle != null && !WhiteList.isTarget(bundle.getString("package"), this.ctx.c.getString("activity"), trackHelper)) {
                throw new ParseException(10002, "Input activityName is " + this.ctx.c.getString("activity"));
            }
        }
        copyBitmap(bitmap);
    }

    private void copyBitmap(Bitmap bitmap) {
        LogUtil.d(TAG, "copyBitmap(), origin bitmap:" + bitmap);
        LogUtil.i(TAG, "copyBitmap(), high vesion");
        try {
            Bitmap asShared = bitmap.asShared();
            if (asShared != bitmap) {
                this.ctx.b = asShared;
                return;
            }
            throw new ParseException(10009);
        } catch (Exception unused) {
            LogUtil.e(TAG, "copyBitmap() fail");
            throw new ParseException(10009);
        }
    }

    private void doParseWhenSensitiveAsync() {
        LogUtil.i(TAG, "doParseWhenSensitiveAsync() start");
        TrackHelper trackHelper = new TrackHelper(this.context);
        trackHelper.add(TrackHelper.KEY_ACTION_NAME, "2");
        trackHelper.add("sdk_version", "30003");
        trackHelper.add("skill_version", chosenSkillVersion + "");
        parseSensitiveRegionsAsync(trackHelper, new e(trackHelper, System.currentTimeMillis()));
    }

    private static int getOplusVersion() {
        try {
            LogUtil.i(TAG, "getOplusVersion() osVersion:" + OplusBuild.getOplusOSVERSION());
            return OplusBuild.getOplusOSVERSION();
        } catch (Exception unused) {
            LogUtil.e(TAG, "getOplusVersion() osVersion error");
            return -1;
        }
    }

    public static int getSdkVersion() {
        return BuildConfig.PIX_VERSION_CODE;
    }

    public static int getSupport(Context context) {
        return PixelateSdkProxy.getSupport(context);
    }

    private synchronized void init(Context context, Bitmap bitmap, String str, String str2, TrackHelper trackHelper, int i) {
        LogUtil.i(TAG, "init(): start");
        if (context != null) {
            f fVar = this.ctx;
            if (fVar != null && fVar.d) {
                throw new ParseException(10004);
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.context = context.getApplicationContext();
            this.ctx = new f();
            if (!str.equals("photo")) {
                this.ctx.c = new Bundle();
                this.ctx.c.putString("package", str);
                this.ctx.c.putString("activity", str2);
            }
            checkEnvironment(this.context);
            checkPicContext(bitmap, trackHelper, i);
            PixelateSdkProxy.getInstance().init(this.context, trackHelper);
            this.ctx.d = true;
            long currentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = new StringBuilder();
            long j = currentTimeMillis2 - currentTimeMillis;
            sb.append(j);
            sb.append("");
            trackHelper.add(TrackHelper.KEY_INIT_TIME, sb.toString());
            LogUtil.i(TAG, "init(): done, timeCost:" + j);
        } else {
            throw new ParseException(10001);
        }
    }

    public static void initAsync(Context context, InitCallBack initCallBack) {
        LogUtil.i(TAG, "initAsync: start");
        if (initAsyncResult == null) {
            synchronized (PicPrivacyParser.class) {
                if (initAsyncResult == null) {
                    PixelateSdkProxy instance = PixelateSdkProxy.getInstance();
                    TrackHelper trackHelper = new TrackHelper(context);
                    trackHelper.add(TrackHelper.KEY_ACTION_NAME, "3");
                    trackHelper.add("sdk_version", "30003");
                    Cache.getInstance().executorService().execute(new Runnable(context, instance, trackHelper, initCallBack) { // from class: com.oplus.aiunit.vision.g3h

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ Context f4406a;
                        public final /* synthetic */ PixelateSdkProxy b;
                        public final /* synthetic */ TrackHelper c;
                        public final /* synthetic */ PicPrivacyParser.InitCallBack d;

                        {
                            this.f4406a = r1;
                            this.b = r2;
                            this.c = r3;
                            this.d = r4;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            PicPrivacyParser.lambda$initAsync$4(this.f4406a, this.b, this.c, this.d);
                        }
                    });
                    return;
                }
            }
        }
        initCallBack.onSuccess(initAsyncResult);
    }

    public static boolean isInit(Context context) {
        return hasInit;
    }

    private synchronized boolean isSensitive(TrackHelper trackHelper, int i) {
        LogUtil.i(TAG, "isSensitive(): start");
        long currentTimeMillis = System.currentTimeMillis();
        f fVar = this.ctx;
        if (fVar == null || !fVar.d) {
            throw new ParseException(10006);
        }
        if (fVar.e == null) {
            Bitmap bitmap = fVar.b;
            if (bitmap == null || bitmap.isRecycled()) {
                throw new ParseException(10000);
            }
            f fVar2 = this.ctx;
            PixelateSdkProxy instance = PixelateSdkProxy.getInstance();
            f fVar3 = this.ctx;
            fVar2.e = instance.requestImType(fVar3.b, fVar3.c, trackHelper, i);
        }
        long currentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("isSensitive(): done, timeCost:");
        long j = currentTimeMillis2 - currentTimeMillis;
        sb.append(j);
        LogUtil.i(TAG, sb.toString());
        trackHelper.add(TrackHelper.KEY_SENSITIVE_TIME, j + "");
        if (this.ctx.e.equals("NONE")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$cancel$6() {
        boolean cancel = PixelateSdkProxy.getInstance().cancel();
        LogUtil.i(TAG, "cancel() " + cancel);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$initAsync$4(Context context, PixelateSdkProxy pixelateSdkProxy, TrackHelper trackHelper, InitCallBack initCallBack) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            checkEnvironment(context);
            pixelateSdkProxy.init(context.getApplicationContext(), trackHelper);
            int serviceVersion = pixelateSdkProxy.getServiceVersion();
            int requestSkillVersion = pixelateSdkProxy.requestSkillVersion(trackHelper);
            chosenSkillVersion = requestSkillVersion;
            initAsyncResult = new InitResult(serviceVersion, requestSkillVersion, 0);
            long currentTimeMillis2 = System.currentTimeMillis();
            trackHelper.add("skill_version", requestSkillVersion + "");
            trackHelper.add(TrackHelper.KEY_INIT_TIME, (currentTimeMillis2 - currentTimeMillis) + "");
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "0");
            trackHelper.track();
            hasInit = true;
            initCallBack.onSuccess(initAsyncResult);
        } catch (ParseException e2) {
            trackHelper.add(TrackHelper.KEY_EXP_CODE, e2.getCode() + "");
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "1");
            trackHelper.track();
            hasInit = false;
            initCallBack.onFailure(e2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$isSensitiveAsync$0(Context context, Bitmap bitmap, String str, String str2, TrackHelper trackHelper, long j, CallBack1 callBack1, long j2) {
        Object obj = new Object();
        synchronized (obj) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            try {
                isSensitiveAsync(context, bitmap, str, str2, trackHelper, new b(obj, trackHelper, j, atomicInteger, callBack1));
                obj.wait(j2);
                if (atomicInteger.compareAndSet(0, 3)) {
                    LogUtil.i(TAG, "isSensitiveAsync(): onTimeout");
                    callBack1.onTimeout();
                }
            } catch (InterruptedException unused) {
                LogUtil.e(TAG, "isSensitiveAsync(): interrupted exp");
                ParseException parseException = new ParseException(10003);
                if (atomicInteger.compareAndSet(0, 2)) {
                    callBack1.onFailure(parseException);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$isSensitiveAsync$2(Context context, Bitmap bitmap, String str, String str2, TrackHelper trackHelper, CallBack1 callBack1) {
        try {
            init(context, bitmap, str, str2, trackHelper, chosenSkillVersion);
            boolean isSensitive = isSensitive(trackHelper, chosenSkillVersion);
            callBack1.onSuccess(isSensitive);
            if (isSensitive) {
                doParseWhenSensitiveAsync();
            } else {
                release();
            }
        } catch (ParseException e2) {
            while (true) {
                callBack1.onFailure(e2);
                release();
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$parseSensitiveRegionsAsync$1(TrackHelper trackHelper, long j, CallBack2 callBack2, long j2) {
        Object obj = new Object();
        synchronized (obj) {
            AtomicInteger atomicInteger = new AtomicInteger(0);
            try {
                parseSensitiveRegionsAsync(trackHelper, new d(obj, trackHelper, j, atomicInteger, callBack2));
                obj.wait(j2);
                if (atomicInteger.compareAndSet(0, 3)) {
                    LogUtil.i(TAG, "parseSensitiveRegionsAsync(): onTimeout");
                    callBack2.onTimeout();
                    obj.notifyAll();
                }
            } catch (InterruptedException unused) {
                LogUtil.e(TAG, "parseSensitiveRegionsAsync(): InterruptedException");
                ParseException parseException = new ParseException(10003);
                if (atomicInteger.compareAndSet(0, 2)) {
                    callBack2.onFailure(parseException);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$parseSensitiveRegionsAsync$3(TrackHelper trackHelper, CallBack2 callBack2) {
        try {
            callBack2.onSuccess(parseSensitiveRegions(trackHelper, chosenSkillVersion));
        } catch (ParseException e2) {
            callBack2.onFailure(e2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$userFeedBack$5(boolean z) {
        TrackHelper trackHelper = new TrackHelper(this.context);
        int i = 0;
        int i2 = 0;
        for (SensitiveRegion sensitiveRegion : this.ctx.f.defaultRegions) {
            if (sensitiveRegion.getSensitiveType().equals("head")) {
                i++;
            } else if (sensitiveRegion.getSensitiveType().equals("nick")) {
                i2++;
            }
        }
        trackHelper.add("sdk_version", "30003");
        trackHelper.add(TrackHelper.KEY_SEV_VERSION, PixelateSdkProxy.getInstance().getServiceVersion() + "");
        trackHelper.add("type", this.ctx.e);
        trackHelper.add(TrackHelper.KEY_HEAD_NUM, String.valueOf(i));
        trackHelper.add(TrackHelper.KEY_NICK_NUM, String.valueOf(i2));
        trackHelper.add(TrackHelper.KEY_CANCEL, String.valueOf(z));
        trackHelper.track(TrackHelper.USER_FEEDBACK_ID);
    }

    private synchronized ParseResult parseSensitiveRegions(TrackHelper trackHelper, int i) {
        LogUtil.i(TAG, "parseSensitiveRegions() start");
        long currentTimeMillis = System.currentTimeMillis();
        f fVar = this.ctx;
        if (fVar == null || !fVar.d) {
            throw new ParseException(10006);
        }
        if (fVar.c == null) {
            trackHelper.add(TrackHelper.KEY_ENTRY, "0");
        } else {
            trackHelper.add(TrackHelper.KEY_ENTRY, "1");
        }
        f fVar2 = this.ctx;
        ParseResult parseResult = fVar2.f;
        if (parseResult != null) {
            return parseResult;
        }
        String str = fVar2.e;
        if (str != null) {
            try {
                if (!str.equals("NONE")) {
                    Bitmap bitmap = this.ctx.b;
                    if (bitmap == null || bitmap.isRecycled()) {
                        throw new ParseException(10000);
                    }
                    PixelateSdkProxy instance = PixelateSdkProxy.getInstance();
                    f fVar3 = this.ctx;
                    ParseResult requestImSensitiveRegions = instance.requestImSensitiveRegions(fVar3.b, fVar3.e, trackHelper, i);
                    this.ctx.f = requestImSensitiveRegions;
                    long currentTimeMillis2 = System.currentTimeMillis();
                    LogUtil.i(TAG, "parseSensitiveRegions(): done, timeCost:" + (currentTimeMillis2 - currentTimeMillis));
                    release();
                    return requestImSensitiveRegions;
                }
                throw new ParseException(10005);
            } catch (ParseException e2) {
                throw e2;
            }
        } else {
            throw new ParseException(10011);
        }
    }

    private synchronized void release() {
        Bitmap bitmap;
        f fVar = this.ctx;
        if (!(fVar == null || (bitmap = fVar.b) == null)) {
            try {
                bitmap.recycle();
                this.ctx.b = null;
                LogUtil.i(TAG, "release() success");
            } catch (Exception e2) {
                LogUtil.e(TAG, "release() fail".concat(e2.getClass().getName()));
            }
        }
    }

    public void cancel() {
        Cache.getInstance().executorService().execute(new j3h());
    }

    public void isSensitiveAsync(Context context, Bitmap bitmap, String str, String str2, long j, CallBack1 callBack1) {
        LogUtil.i(TAG, "isSensitiveAsync(): start");
        TrackHelper trackHelper = new TrackHelper(context);
        trackHelper.add(TrackHelper.KEY_ACTION_NAME, "0");
        trackHelper.add(TrackHelper.KEY_ENTRY, "1");
        if (str.equals("photo")) {
            trackHelper.add(TrackHelper.KEY_ENTRY, "0");
        }
        trackHelper.add("sdk_version", "30003");
        trackHelper.add("skill_version", chosenSkillVersion + "");
        long currentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            isSensitiveAsync(context, bitmap, str, str2, trackHelper, new a(trackHelper, currentTimeMillis, callBack1));
        } else {
            Cache.getInstance().executorService().execute(new Runnable(context, bitmap, str, str2, trackHelper, currentTimeMillis, callBack1, j) { // from class: com.oplus.aiunit.vision.e3h
                public final /* synthetic */ Context b;
                public final /* synthetic */ Bitmap c;
                public final /* synthetic */ String d;
                public final /* synthetic */ String e;
                public final /* synthetic */ TrackHelper f;
                public final /* synthetic */ long g;
                public final /* synthetic */ PicPrivacyParser.CallBack1 h;
                public final /* synthetic */ long i;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                    this.h = r9;
                    this.i = r10;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PicPrivacyParser.this.lambda$isSensitiveAsync$0(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
                }
            });
        }
    }

    public void parseSensitiveRegionsAsync(long j, CallBack2 callBack2) {
        LogUtil.i(TAG, "parseSensitiveRegionsAsync(): start");
        TrackHelper trackHelper = new TrackHelper(this.context);
        trackHelper.add(TrackHelper.KEY_ACTION_NAME, "1");
        trackHelper.add("sdk_version", "30003");
        trackHelper.add("skill_version", chosenSkillVersion + "");
        long currentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            parseSensitiveRegionsAsync(trackHelper, new c(trackHelper, currentTimeMillis, callBack2));
        } else {
            Cache.getInstance().executorService().execute(new Runnable(trackHelper, currentTimeMillis, callBack2, j) { // from class: com.oplus.aiunit.vision.f3h
                public final /* synthetic */ TrackHelper b;
                public final /* synthetic */ long c;
                public final /* synthetic */ PicPrivacyParser.CallBack2 d;
                public final /* synthetic */ long e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r5;
                    this.e = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PicPrivacyParser.this.lambda$parseSensitiveRegionsAsync$1(this.b, this.c, this.d, this.e);
                }
            });
        }
    }

    public void userFeedBack(boolean z) {
        f fVar = this.ctx;
        if (fVar.f != null && !fVar.f15999a) {
            fVar.f15999a = true;
            Cache.getInstance().executorService().execute(new Runnable(z) { // from class: com.oplus.aiunit.vision.i3h
                public final /* synthetic */ boolean b;

                {
                    this.b = r2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    PicPrivacyParser.this.lambda$userFeedBack$5(this.b);
                }
            });
        }
    }

    public PicPrivacyParser(Context context) {
        this.ctx = null;
        this.context = null;
        this.context = context.getApplicationContext();
    }

    private void parseSensitiveRegionsAsync(TrackHelper trackHelper, CallBack2 callBack2) {
        LogUtil.i(TAG, "parseSensitiveRegionsAsync() start");
        Cache.getInstance().executorService().execute(new Runnable(trackHelper, callBack2) { // from class: com.oplus.aiunit.vision.h3h
            public final /* synthetic */ TrackHelper b;
            public final /* synthetic */ PicPrivacyParser.CallBack2 c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PicPrivacyParser.this.lambda$parseSensitiveRegionsAsync$3(this.b, this.c);
            }
        });
    }

    private void isSensitiveAsync(Context context, Bitmap bitmap, String str, String str2, TrackHelper trackHelper, CallBack1 callBack1) {
        LogUtil.i(TAG, "isSensitiveAsync(): start");
        Cache.getInstance().executorService().execute(new Runnable(context, bitmap, str, str2, trackHelper, callBack1) { // from class: com.oplus.aiunit.vision.d3h
            public final /* synthetic */ Context b;
            public final /* synthetic */ Bitmap c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;
            public final /* synthetic */ TrackHelper f;
            public final /* synthetic */ PicPrivacyParser.CallBack1 g;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PicPrivacyParser.this.lambda$isSensitiveAsync$2(this.b, this.c, this.d, this.e, this.f, this.g);
            }
        });
    }

    /* loaded from: classes11.dex */
    public class a implements CallBack1 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TrackHelper f15994a;
        public final /* synthetic */ long b;
        public final /* synthetic */ CallBack1 c;

        public a(TrackHelper trackHelper, long j, CallBack1 callBack1) {
            this.f15994a = trackHelper;
            this.b = j;
            this.c = callBack1;
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onFailure(ParseException parseException) {
            LogUtil.i(PicPrivacyParser.TAG, "isSensitiveAsync(): onFailure");
            String valueOf = String.valueOf(parseException.getCode());
            TrackHelper trackHelper = this.f15994a;
            trackHelper.add(TrackHelper.KEY_EXP_CODE, valueOf);
            if (!(parseException.getCode() == 10002 || parseException.getCode() == 10007)) {
                trackHelper.add(TrackHelper.KEY_CALL_BACK, "1");
                trackHelper.track();
            }
            this.c.onFailure(parseException);
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onSuccess(boolean z) {
            LogUtil.i(PicPrivacyParser.TAG, "isSensitiveAsync(): onSuccess");
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf = String.valueOf(PicPrivacyParser.this.ctx.e);
            TrackHelper trackHelper = this.f15994a;
            trackHelper.add("type", valueOf);
            trackHelper.add(TrackHelper.KEY_IS_SENSITIVE, String.valueOf(z));
            trackHelper.add(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(currentTimeMillis - this.b));
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "0");
            trackHelper.track();
            this.c.onSuccess(z);
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onTimeout() {
        }
    }

    /* loaded from: classes11.dex */
    public class b implements CallBack1 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Object f15995a;
        public final /* synthetic */ TrackHelper b;
        public final /* synthetic */ long c;
        public final /* synthetic */ AtomicInteger d;
        public final /* synthetic */ CallBack1 e;

        public b(Object obj, TrackHelper trackHelper, long j, AtomicInteger atomicInteger, CallBack1 callBack1) {
            this.f15995a = obj;
            this.b = trackHelper;
            this.c = j;
            this.d = atomicInteger;
            this.e = callBack1;
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onFailure(ParseException parseException) {
            LogUtil.i(PicPrivacyParser.TAG, "isSensitiveAsync(): onFailure");
            synchronized (this.f15995a) {
                this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(parseException.getCode()));
                if (this.d.compareAndSet(0, 2)) {
                    if (!(parseException.getCode() == 10002 || parseException.getCode() == 10007)) {
                        this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                        this.b.track();
                    }
                    this.e.onFailure(parseException);
                } else if (this.d.get() == 2) {
                    this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(10003));
                    this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                    this.b.track();
                } else if (this.d.get() == 3) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "2");
                    this.b.track();
                }
                this.f15995a.notifyAll();
            }
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onSuccess(boolean z) {
            LogUtil.i(PicPrivacyParser.TAG, "isSensitiveAsync(): onSuccess");
            synchronized (this.f15995a) {
                long currentTimeMillis = System.currentTimeMillis();
                this.b.add("type", String.valueOf(PicPrivacyParser.this.ctx.e));
                this.b.add(TrackHelper.KEY_IS_SENSITIVE, String.valueOf(z));
                this.b.add(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(currentTimeMillis - this.c));
                if (this.d.compareAndSet(0, 1)) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "0");
                    this.b.track();
                    this.e.onSuccess(z);
                } else if (this.d.get() == 2) {
                    this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(10003));
                    this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                    this.b.track();
                } else if (this.d.get() == 3) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "2");
                    this.b.track();
                }
                this.f15995a.notifyAll();
            }
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack1
        public final void onTimeout() {
        }
    }

    /* loaded from: classes11.dex */
    public class c implements CallBack2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TrackHelper f15996a;
        public final /* synthetic */ long b;
        public final /* synthetic */ CallBack2 c;

        public c(TrackHelper trackHelper, long j, CallBack2 callBack2) {
            this.f15996a = trackHelper;
            this.b = j;
            this.c = callBack2;
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onFailure(ParseException parseException) {
            LogUtil.i(PicPrivacyParser.TAG, "parseSensitiveRegionsAsync(): onFailure");
            String valueOf = String.valueOf(parseException.getCode());
            TrackHelper trackHelper = this.f15996a;
            trackHelper.add(TrackHelper.KEY_EXP_CODE, valueOf);
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "1");
            trackHelper.track();
            this.c.onFailure(parseException);
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onSuccess(ParseResult parseResult) {
            LogUtil.i(PicPrivacyParser.TAG, "parseSensitiveRegionsAsync(): onSuccess");
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf = String.valueOf(PicPrivacyParser.this.ctx.e);
            TrackHelper trackHelper = this.f15996a;
            trackHelper.add("type", valueOf);
            trackHelper.add(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(currentTimeMillis - this.b));
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "0");
            trackHelper.track();
            this.c.onSuccess(parseResult);
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onTimeout() {
        }
    }

    /* loaded from: classes11.dex */
    public class d implements CallBack2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Object f15997a;
        public final /* synthetic */ TrackHelper b;
        public final /* synthetic */ long c;
        public final /* synthetic */ AtomicInteger d;
        public final /* synthetic */ CallBack2 e;

        public d(Object obj, TrackHelper trackHelper, long j, AtomicInteger atomicInteger, CallBack2 callBack2) {
            this.f15997a = obj;
            this.b = trackHelper;
            this.c = j;
            this.d = atomicInteger;
            this.e = callBack2;
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onFailure(ParseException parseException) {
            LogUtil.i(PicPrivacyParser.TAG, "parseSensitiveRegionsAsync(): onFailure");
            synchronized (this.f15997a) {
                this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(parseException.getCode()));
                if (this.d.compareAndSet(0, 2)) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                    this.b.track();
                    this.e.onFailure(parseException);
                } else if (this.d.get() == 2) {
                    this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(10003));
                    this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                    this.b.track();
                } else if (this.d.get() == 3) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "2");
                    this.b.track();
                }
                this.f15997a.notifyAll();
            }
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onSuccess(ParseResult parseResult) {
            LogUtil.i(PicPrivacyParser.TAG, "parseSensitiveRegionsAsync(): onSuccess");
            synchronized (this.f15997a) {
                long currentTimeMillis = System.currentTimeMillis();
                this.b.add("type", String.valueOf(PicPrivacyParser.this.ctx.e));
                this.b.add(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(currentTimeMillis - this.c));
                if (this.d.compareAndSet(0, 1)) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "0");
                    this.b.track();
                    this.e.onSuccess(parseResult);
                } else if (this.d.get() == 2) {
                    this.b.add(TrackHelper.KEY_EXP_CODE, String.valueOf(10003));
                    this.b.add(TrackHelper.KEY_CALL_BACK, "1");
                    this.b.track();
                } else if (this.d.get() == 3) {
                    this.b.add(TrackHelper.KEY_CALL_BACK, "2");
                    this.b.track();
                }
                this.f15997a.notifyAll();
            }
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onTimeout() {
        }
    }

    /* loaded from: classes11.dex */
    public class e implements CallBack2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TrackHelper f15998a;
        public final /* synthetic */ long b;

        public e(TrackHelper trackHelper, long j) {
            this.f15998a = trackHelper;
            this.b = j;
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onFailure(ParseException parseException) {
            LogUtil.i(PicPrivacyParser.TAG, "doParseWhenSensitiveAsync(): onFailure");
            String valueOf = String.valueOf(parseException.getCode());
            TrackHelper trackHelper = this.f15998a;
            trackHelper.add(TrackHelper.KEY_EXP_CODE, valueOf);
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "1");
            trackHelper.track();
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onSuccess(ParseResult parseResult) {
            LogUtil.i(PicPrivacyParser.TAG, "doParseWhenSensitiveAsync(): onSuccess");
            long currentTimeMillis = System.currentTimeMillis();
            String valueOf = String.valueOf(PicPrivacyParser.this.ctx.e);
            TrackHelper trackHelper = this.f15998a;
            trackHelper.add("type", valueOf);
            trackHelper.add(TrackHelper.KEY_TOTAL_COST_TIME, String.valueOf(currentTimeMillis - this.b));
            trackHelper.add(TrackHelper.KEY_CALL_BACK, "0");
            trackHelper.track();
        }

        @Override // com.oplus.stdmpp.pixelatesdk.PicPrivacyParser.CallBack2
        public final void onTimeout() {
        }
    }
}
