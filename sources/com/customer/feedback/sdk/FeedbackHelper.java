package com.customer.feedback.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.util.H5Callback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.cfo;
import com.oplus.aiunit.vision.dt7;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.et7;
import com.oplus.aiunit.vision.fhe;
import com.oplus.aiunit.vision.gfo;
import com.oplus.aiunit.vision.gt7;
import com.oplus.aiunit.vision.ht7;
import com.oplus.aiunit.vision.ieo;
import com.oplus.aiunit.vision.it7;
import com.oplus.aiunit.vision.ita;
import com.oplus.aiunit.vision.jt7;
import com.oplus.aiunit.vision.kt7;
import com.oplus.aiunit.vision.seo;
import com.oplus.aiunit.vision.veo;
import com.oplus.aiunit.vision.w90;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 /2\u00020\u0001:\u000b/0123456789B\u0011\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b-\u0010.J\u001a\u0010\u0006\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u001a\u0010\f\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ$\u0010\u000e\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\"\u0010\u0012\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J,\u0010\u0012\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010#\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010$\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010%\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004J\u0010\u0010&\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0004R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006:"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper;", "", "Landroid/app/Activity;", "activity", "", "code", "openFeedbackWithCode", "openFeedback", "Landroid/content/Context;", "context", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "uploadListener", "openFeedBackUpLog", "productCode", "openFeedBackUpLogWithCode", "", "redirect", "upgrade_product_code", "openFeedbackRedirect", "page", "", "type", "setCommonOrientationType", "getCommonOrientationType", "()Ljava/lang/Integer;", "setLargeScreenOrientation", "getLargeScreenOrientation", "Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "listener", "setNetworkStatusListener", "Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "setImageAccessAgreeStatusListener", RequestData.TYPE_LOG, "", "fbLogD", "fbLogI", "fbLogW", "fbLogE", "fbLogV", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/customer/feedback/sdk/feedbacka;", "feedbackApi", "Lcom/customer/feedback/sdk/feedbacka;", "<init>", "(Landroid/content/Context;)V", "Companion", "CustomerLogCallback", "DataCallBack", "ENV", "FBuiMode", "FbAreaCode", "ImageAccessAgreeStatusListener", "NetworkStatusListener", "RequestMadeCallback", "UploadListener", "WebViewManager", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class FeedbackHelper {
    public static final int CODE_ONLINE_SERVICE;
    public static final int CODE_READ_MESSAGE;
    public static final int CODE_SELF_SERVICE;
    public static final Companion Companion = new Companion(null);
    public static final int ONLINE_CODE_CHANNELID_ERROR;
    public static final int ONLINE_CODE_SUCCESS;
    public static final int ONLINE_CODE_TOKEN_ERROR;
    private static final String TAG;
    private static FeedbackHelper instance;
    private final Context context;
    private feedbacka feedbackApi;

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u0004H\u0007J\b\u0010\u0014\u001a\u00020\u000bH\u0007J\b\u0010\u0015\u001a\u00020\u000bH\u0007J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\"\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0007J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000bH\u0007J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000bH\u0007J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u0004H\u0007J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000bH\u0007J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0007J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0007J\u0012\u0010*\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u0012\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010-H\u0007J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000bH\u0007J \u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u000202H\u0007J\u0010\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u0004H\u0007J\u0010\u00107\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\u0004H\u0007J\u0010\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0004H\u0007J\u001c\u0010;\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u0010=\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010>\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010?H\u0007J\u0010\u0010@\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020)H\u0007J\u0012\u0010B\u001a\u00020\u000f2\b\u0010C\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010D\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020)H\u0007J\u0010\u0010F\u001a\u00020\u000f2\u0006\u0010E\u001a\u00020)H\u0007J\u0010\u0010G\u001a\u00020\u000f2\u0006\u0010H\u001a\u00020)H\u0007J\u0010\u0010I\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020)H\u0007J\u0010\u0010K\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020)H\u0007J\u0010\u0010M\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020)H\u0007J\u0012\u0010O\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010PH\u0007J\u0010\u0010Q\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020)H\u0007J\u0010\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000bH\u0007J\u0010\u0010U\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u0004H\u0007J\u0010\u0010V\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020)H\u0007J\u0010\u0010X\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020\u0004H\u0007J\u0012\u0010Z\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010[H\u0007J\u0010\u0010\\\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\u000bH\u0007J\u0010\u0010]\u001a\u00020\u000f2\u0006\u0010^\u001a\u00020\u000bH\u0007J\u0018\u0010_\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020)2\u0006\u0010`\u001a\u00020)H\u0007J\u0010\u0010a\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020)H\u0007J^\u0010c\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010d\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010h2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0019H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$Companion;", "", "()V", "CODE_ONLINE_SERVICE", "", "CODE_READ_MESSAGE", "CODE_SELF_SERVICE", "ONLINE_CODE_CHANNELID_ERROR", "ONLINE_CODE_SUCCESS", "ONLINE_CODE_TOKEN_ERROR", "TAG", "", "instance", "Lcom/customer/feedback/sdk/FeedbackHelper;", "clearExtraData", "", "clearPrivacyBehaviorAgree", "context", "Landroid/content/Context;", "getDarkBackgroundColor", "getFeedbackVersion", "getId", "getInstance", "getUnreadCount", Constants.METHOD_CALLBACK, "Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", "Ljava/lang/Integer;", "setAccountToken", "token", "setAppFlag", RequestParamConstant.PARAM_KEY_FLAG, "setAppName", "appName", "setAppNameResId", "resId", "setAppVersion", com.oplus.aiunit.eraser.data.RequestParamConstant.PARAM_KEY_APP_VERSION, "setCVersion", "cVersion", "setCheckPrivacyBehaviorAgreeInExp", "forceCheck", "", "setCredentialProtectedStorageContext", "setCustomerLogCallback", "listener", "Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "setCustomerLogPathAndUpload", "path", "setDarkBackgroundColor", Paint.M_RED, "", Paint.M_GREEN, Paint.M_BLUE, "setDarkThemeColor", "color", "setDataSavedCountry", "country", "setEnv", "env", "setExtraData", "key", "data", "setH5Callback", "Lcom/customer/feedback/sdk/util/H5Callback;", "setIPCollection", "needCollect", "setId", "id", "setInterceptOnlineService", "intercept", "setInterceptSelfService", "setIsNeedJumpCenterPage", "needJump", "setLogDebugging", "debugging", "setLogReminder", NotificationCompat.CATEGORY_REMINDER, "setNetworkUserAgree", "isNetworkUserAgree", "setRequestMadeListener", "Lcom/customer/feedback/sdk/FeedbackHelper$RequestMadeCallback;", "setSupportLogKit", GalleryOpenProvider.IS_SUPPORT, "setTestUrl", MapBundleKey.MapObjKey.OBJ_URL, "setThemeColor", "setThirdWebDomStorageEnabled", "enable", "setUiMode", "uiMode", "setUploadListener", "Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "setUserAccountID", "setUserAccountName", "userAccountName", "setUserPrivacyBehaviorAgree", "isImageAccessUserAgree", "setWebViewDebugMode", "isDebug", "uploadFeedbackToFms", "feedbackContent", "productCode", RequestData.TYPE_CONTACT, "extraParam", "", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void getUnreadCount$lambda$4$lambda$3(DataCallBack dataCallBack, boolean z, String str, Integer num) {
            int i;
            if (dataCallBack != null) {
                if (num == null) {
                    i = 0;
                } else {
                    i = num.intValue();
                }
                dataCallBack.onResult(z, str, Integer.valueOf(i));
            }
        }

        public static final void setCustomerLogCallback$lambda$1(CustomerLogCallback customerLogCallback) {
            if (customerLogCallback != null) {
                customerLogCallback.startUploadCustomerLog();
            }
        }

        public static final void setH5Callback$lambda$2(H5Callback h5Callback, int i, String str, String str2) {
            if (h5Callback != null) {
                h5Callback.callback(i, str, str2);
            }
        }

        public static final void setUploadListener$lambda$0(UploadListener uploadListener, boolean z) {
            if (uploadListener != null) {
                uploadListener.onUploaded(z);
            }
        }

        public static /* synthetic */ void uploadFeedbackToFms$default(Companion companion, Context context, String str, String str2, String str3, Map map, DataCallBack dataCallBack, int i, Object obj) {
            String str4;
            String str5;
            Map map2;
            DataCallBack dataCallBack2;
            if ((i & 4) != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            if ((i & 8) != 0) {
                str5 = "";
            } else {
                str5 = str3;
            }
            if ((i & 16) != 0) {
                map2 = null;
            } else {
                map2 = map;
            }
            if ((i & 32) != 0) {
                dataCallBack2 = null;
            } else {
                dataCallBack2 = dataCallBack;
            }
            companion.uploadFeedbackToFms(context, str, str4, str5, map2, dataCallBack2);
        }

        public static final void uploadFeedbackToFms$lambda$7(DataCallBack dataCallBack, boolean z, String str, String str2) {
            if (dataCallBack != null) {
                Intrinsics.checkNotNullExpressionValue(str2, "data");
                dataCallBack.onResult(z, str, str2);
            }
            LogUtil.d(FeedbackHelper.TAG, "success: " + z + " msg: " + str + "  data: " + str2);
        }

        @JvmStatic
        public final void clearExtraData() {
            feedbacka.d.clear();
        }

        @JvmStatic
        public final void clearPrivacyBehaviorAgree(Context context) {
            SharedPreferences.Editor edit;
            SharedPreferences.Editor remove;
            Context context2 = feedbacka.f1359feedbackf;
            if (context != null) {
                LogUtil.d(FeedbackHelper.TAG, "clearPrivacyBehaviorAgree: " + context.getPackageName());
                SharedPreferences sharedPreferences = context.getSharedPreferences("feedback_sp", 0);
                if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (remove = edit.remove("key_privacy_behavior_agree")) != null) {
                    remove.apply();
                }
            }
        }

        @JvmStatic
        @ColorInt
        public final int getDarkBackgroundColor() {
            return feedbacka.feedbackb();
        }

        @JvmStatic
        public final String getFeedbackVersion() {
            Context context = feedbacka.f1359feedbackf;
            Intrinsics.checkNotNullExpressionValue("16.1.5", "getFeedbackVersion()");
            return "16.1.5";
        }

        @JvmStatic
        public final String getId() {
            String str = feedbacka.feedbackq;
            if (str == null) {
                return "";
            }
            return str;
        }

        @JvmStatic
        public final synchronized FeedbackHelper getInstance(Context context) {
            if (FeedbackHelper.instance == null) {
                return new FeedbackHelper(context);
            }
            return FeedbackHelper.instance;
        }

        @JvmStatic
        public final void getUnreadCount(Context context, DataCallBack<Integer> dataCallBack) {
            Unit unit;
            if (context != null) {
                it7 it7 = new it7(dataCallBack);
                Context context2 = feedbacka.f1359feedbackf;
                gfo.f4567a.execute(new feedbackb(context, it7));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                LogUtil.e(FeedbackHelper.TAG, "[getUnreadCount] context must not be null");
            }
        }

        @JvmStatic
        public final void setAccountToken(String str) {
            feedbacka.feedbackr = str;
            feedbacka.feedbacke feedbacke = feedbacka.g;
            if (feedbacke != null) {
                ((FeedbackActivity.feedbacki) feedbacke).feedbacka(str);
            }
        }

        @JvmStatic
        public final void setAppFlag(String str) {
            Intrinsics.checkNotNullParameter(str, RequestParamConstant.PARAM_KEY_FLAG);
            feedbacka.feedbackp = str;
        }

        @JvmStatic
        public final void setAppName(String str) {
            Intrinsics.checkNotNullParameter(str, "appName");
            feedbacka.b = str;
        }

        @JvmStatic
        public final void setAppNameResId(int i) {
            feedbacka.feedbacko = i;
        }

        @JvmStatic
        public final void setAppVersion(String str) {
            Intrinsics.checkNotNullParameter(str, com.oplus.aiunit.eraser.data.RequestParamConstant.PARAM_KEY_APP_VERSION);
            feedbacka.feedbackk = str;
        }

        @JvmStatic
        public final void setCVersion(String str) {
            Intrinsics.checkNotNullParameter(str, "cVersion");
            Context context = feedbacka.f1359feedbackf;
            w90.f11606a = str;
        }

        @JvmStatic
        public final void setCheckPrivacyBehaviorAgreeInExp(boolean z) {
            feedbacka.feedbackn = z;
        }

        @JvmStatic
        public final void setCredentialProtectedStorageContext(Context context) {
            feedbacka.feedbacks = context;
        }

        @JvmStatic
        public final void setCustomerLogCallback(CustomerLogCallback customerLogCallback) {
            feedbacka.feedbackt = new jt7(customerLogCallback);
        }

        @JvmStatic
        public final void setCustomerLogPathAndUpload(String str) {
            Intrinsics.checkNotNullParameter(str, "path");
            Context context = feedbacka.f1359feedbackf;
            if (str != null && !str.equals("")) {
                new Thread(new ieo(new cfo(feedbacka.f1359feedbackf), str)).start();
            }
        }

        @JvmStatic
        public final void setDarkBackgroundColor(float f, float f2, float f3) {
            float[] fArr = feedbacka.feedbacku;
            fArr[0] = f;
            fArr[1] = f2;
            fArr[2] = f3;
        }

        @JvmStatic
        public final void setDarkThemeColor(int i) {
            feedbacka.feedbacky = i;
        }

        @JvmStatic
        public final void setDataSavedCountry(int i) {
            Context context = feedbacka.f1359feedbackf;
            fhe.f4138a = "https://static-cn-feedback.heytapmobi.com";
            fhe.b = "https://rest-cn-feedback.heytapmobi.com";
        }

        @JvmStatic
        public final void setEnv(int i) {
            ita.f5629a = i;
            Context context = feedbacka.f1359feedbackf;
            fhe.f4138a = "https://static-cn-feedback.heytapmobi.com";
            fhe.b = "https://rest-cn-feedback.heytapmobi.com";
        }

        @JvmStatic
        public final void setExtraData(String str, String str2) {
            boolean z;
            boolean z2 = false;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (str2 == null || str2.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    feedbacka.d.put(str, str2);
                }
            }
        }

        @JvmStatic
        public final void setH5Callback(H5Callback h5Callback) {
            gt7 gt7 = new gt7(h5Callback);
            Context context = feedbacka.f1359feedbackf;
            veo.d = gt7;
        }

        @JvmStatic
        public final void setIPCollection(boolean z) {
            Context context = feedbacka.f1359feedbackf;
        }

        @JvmStatic
        public final void setId(String str) {
            feedbacka.feedbackq = str;
        }

        @JvmStatic
        public final void setInterceptOnlineService(boolean z) {
            feedbacka.f1358a = z;
        }

        @JvmStatic
        public final void setInterceptSelfService(boolean z) {
            feedbacka.feedbackz = z;
        }

        @JvmStatic
        @Deprecated
        public final void setIsNeedJumpCenterPage(boolean z) {
            Context context = feedbacka.f1359feedbackf;
        }

        @JvmStatic
        public final void setLogDebugging(boolean z) {
            LogUtil.setIsDebugMode(z);
        }

        @JvmStatic
        public final void setLogReminder(boolean z) {
            feedbacka.feedbackv = z;
        }

        @JvmStatic
        public final void setNetworkUserAgree(boolean z) {
            feedbacka.feedbackl = z;
        }

        @JvmStatic
        public final void setRequestMadeListener(RequestMadeCallback requestMadeCallback) {
            feedbacka.f = requestMadeCallback;
        }

        @JvmStatic
        public final void setSupportLogKit(boolean z) {
            Context context = feedbacka.f1359feedbackf;
            LogUtil.d(FeedbackHelper.TAG, "setSupportLogKit = " + z);
            feedbacka.c = z;
        }

        @JvmStatic
        public final void setTestUrl(String str) {
            Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
            Context context = feedbacka.f1359feedbackf;
        }

        @JvmStatic
        public final void setThemeColor(int i) {
            feedbacka.feedbackx = i;
        }

        @JvmStatic
        public final void setThirdWebDomStorageEnabled(boolean z) {
            feedbacka.feedbackw = z;
        }

        @JvmStatic
        public final void setUiMode(int i) {
            feedbacka.feedbacki = i;
        }

        @JvmStatic
        public final void setUploadListener(UploadListener uploadListener) {
            ht7 ht7 = new ht7(uploadListener);
            Context context = feedbacka.f1359feedbackf;
            LogUtil.d("HeaderInterface", "setUploadListener");
            veo.c = ht7;
        }

        @JvmStatic
        public final void setUserAccountID(String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            feedbacka.feedbackh = str;
        }

        @JvmStatic
        public final void setUserAccountName(String str) {
            Intrinsics.checkNotNullParameter(str, "userAccountName");
            feedbacka.f1360feedbackg = str;
        }

        @JvmStatic
        public final void setUserPrivacyBehaviorAgree(boolean z, boolean z2) {
            feedbacka.feedbackl = z;
            feedbacka.feedbackm = z2;
        }

        @JvmStatic
        public final void setWebViewDebugMode(boolean z) {
            feedbacka.e = z;
        }

        @JvmStatic
        public final void uploadFeedbackToFms(Context context, String str, String str2, String str3, Map<String, String> map, DataCallBack<String> dataCallBack) {
            JSONObject jSONObject;
            if (context == null) {
                LogUtil.e(FeedbackHelper.TAG, "[uploadFeedbackToFms] context must not be null");
                if (dataCallBack != null) {
                    dataCallBack.onResult(false, "context must not be null", "");
                }
            } else if (TextUtils.isEmpty(str)) {
                LogUtil.e(FeedbackHelper.TAG, "[uploadFeedbackToFms] feedbackContent must not be null");
                if (dataCallBack != null) {
                    dataCallBack.onResult(false, "feedbackContent must not be null", "");
                }
            } else {
                if (map == null || map.isEmpty()) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(map);
                }
                String str4 = feedbacka.feedbackk;
                if (TextUtils.isEmpty(str4)) {
                    str4 = HeaderInfoHelper.getAppVersion(context);
                }
                JSONObject jSONObject2 = new JSONObject();
                if (TextUtils.isEmpty(str2)) {
                    str2 = HeaderInfoHelper.getAppCode(context);
                }
                jSONObject2.put("productCode", str2);
                jSONObject2.put(RequestData.TYPE_CONTACT, seo.b(str3));
                jSONObject2.put("feedbackContent", str);
                jSONObject2.put("region", HeaderInfoHelper.getRegion(context));
                jSONObject2.put("androidVersion", seo.b(HeaderInfoHelper.getRomVersion()));
                jSONObject2.put(com.oplus.aiunit.eraser.data.RequestParamConstant.PARAM_KEY_APP_VERSION, seo.b(str4));
                jSONObject2.put(RequestData.TYPE_MODEL, seo.b(HeaderInfoHelper.getModel()));
                jSONObject2.put("osVersion", seo.b(HeaderInfoHelper.getVersion()));
                jSONObject2.put(RequestData.TYPE_BRAND, seo.b(HeaderInfoHelper.getBrand()));
                jSONObject2.put("extra", jSONObject);
                feedbacka.feedbackb(context, jSONObject2.toString(), new kt7(dataCallBack));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$CustomerLogCallback;", "", "startUploadCustomerLog", "", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface CustomerLogCallback {
        void startUploadCustomerLog();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J'\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$DataCallBack;", ExifInterface.GPS_DIRECTION_TRUE, "", "onResult", "", "success", "", NotificationCompat.CATEGORY_MESSAGE, "", "t", "(ZLjava/lang/String;Ljava/lang/Object;)V", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface DataCallBack<T> {
        void onResult(boolean z, String str, T t);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ENV;", "", "()V", "DEV", "", "RELEASE", "TEST", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ENV {
        public static final int DEV;
        public static final ENV INSTANCE = new ENV();
        public static final int RELEASE;
        public static final int TEST;

        private ENV() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FBuiMode;", "", "()V", "AUTO", "", "DARK", "LIGHT", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FBuiMode {
        public static final int AUTO;
        public static final int DARK;
        public static final FBuiMode INSTANCE = new FBuiMode();
        public static final int LIGHT;

        private FBuiMode() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$FbAreaCode;", "", "()V", "CN", "", "IN", "RU", "SG", "VN", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class FbAreaCode {
        public static final int CN;
        public static final int IN;
        public static final FbAreaCode INSTANCE = new FbAreaCode();
        public static final int RU;
        public static final int SG;
        public static final int VN;

        private FbAreaCode() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$ImageAccessAgreeStatusListener;", "", "returnImageAccessAgreeStatus", "", "isUserAgree", "", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface ImageAccessAgreeStatusListener {
        void returnImageAccessAgreeStatus(boolean z);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$NetworkStatusListener;", "", "returnNetworkStatus", "", "isNetworkUserAgree", "", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface NetworkStatusListener {
        void returnNetworkStatus(boolean z);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$RequestMadeCallback;", "", "onRequestMade", "", "list", "", "Lcom/customer/feedback/sdk/model/RequestData;", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface RequestMadeCallback {
        void onRequestMade(List<? extends RequestData> list);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$UploadListener;", "", "onUploaded", "", "checked", "", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface UploadListener {
        void onUploaded(boolean z);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0017¨\u0006\b"}, d2 = {"Lcom/customer/feedback/sdk/FeedbackHelper$WebViewManager;", "", "()V", "setProxyClass", "", ExifInterface.GPS_DIRECTION_TRUE, "clazz", "Ljava/lang/Class;", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class WebViewManager {
        public static final WebViewManager INSTANCE = new WebViewManager();

        private WebViewManager() {
        }

        @JvmStatic
        public static <T> void setProxyClass(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            FeedbackThirdWebManager.getInstance().setTargetClass(cls);
        }
    }

    public FeedbackHelper(Context context) {
        this.context = context;
        this.feedbackApi = feedbacka.feedbackb(context);
    }

    @JvmStatic
    public static final void clearExtraData() {
        Companion.clearExtraData();
    }

    @JvmStatic
    public static final void clearPrivacyBehaviorAgree(Context context) {
        Companion.clearPrivacyBehaviorAgree(context);
    }

    @JvmStatic
    @ColorInt
    public static final int getDarkBackgroundColor() {
        return Companion.getDarkBackgroundColor();
    }

    @JvmStatic
    public static final String getFeedbackVersion() {
        return Companion.getFeedbackVersion();
    }

    @JvmStatic
    public static final String getId() {
        return Companion.getId();
    }

    @JvmStatic
    public static final synchronized FeedbackHelper getInstance(Context context) {
        FeedbackHelper instance2;
        synchronized (FeedbackHelper.class) {
            instance2 = Companion.getInstance(context);
        }
        return instance2;
    }

    @JvmStatic
    public static final void getUnreadCount(Context context, DataCallBack<Integer> dataCallBack) {
        Companion.getUnreadCount(context, dataCallBack);
    }

    public static final void openFeedBackUpLog$lambda$5$lambda$4(UploadListener uploadListener, boolean z) {
        if (uploadListener != null) {
            uploadListener.onUploaded(z);
        }
    }

    public static final void openFeedBackUpLogWithCode$lambda$8$lambda$7(UploadListener uploadListener, boolean z) {
        if (uploadListener != null) {
            uploadListener.onUploaded(z);
        }
    }

    @JvmStatic
    public static final void setAccountToken(String str) {
        Companion.setAccountToken(str);
    }

    @JvmStatic
    public static final void setAppFlag(String str) {
        Companion.setAppFlag(str);
    }

    @JvmStatic
    public static final void setAppName(String str) {
        Companion.setAppName(str);
    }

    @JvmStatic
    public static final void setAppNameResId(int i) {
        Companion.setAppNameResId(i);
    }

    @JvmStatic
    public static final void setAppVersion(String str) {
        Companion.setAppVersion(str);
    }

    @JvmStatic
    public static final void setCVersion(String str) {
        Companion.setCVersion(str);
    }

    @JvmStatic
    public static final void setCheckPrivacyBehaviorAgreeInExp(boolean z) {
        Companion.setCheckPrivacyBehaviorAgreeInExp(z);
    }

    @JvmStatic
    public static final void setCredentialProtectedStorageContext(Context context) {
        Companion.setCredentialProtectedStorageContext(context);
    }

    @JvmStatic
    public static final void setCustomerLogCallback(CustomerLogCallback customerLogCallback) {
        Companion.setCustomerLogCallback(customerLogCallback);
    }

    @JvmStatic
    public static final void setCustomerLogPathAndUpload(String str) {
        Companion.setCustomerLogPathAndUpload(str);
    }

    @JvmStatic
    public static final void setDarkBackgroundColor(float f, float f2, float f3) {
        Companion.setDarkBackgroundColor(f, f2, f3);
    }

    @JvmStatic
    public static final void setDarkThemeColor(int i) {
        Companion.setDarkThemeColor(i);
    }

    @JvmStatic
    public static final void setDataSavedCountry(int i) {
        Companion.setDataSavedCountry(i);
    }

    @JvmStatic
    public static final void setEnv(int i) {
        Companion.setEnv(i);
    }

    @JvmStatic
    public static final void setExtraData(String str, String str2) {
        Companion.setExtraData(str, str2);
    }

    @JvmStatic
    public static final void setH5Callback(H5Callback h5Callback) {
        Companion.setH5Callback(h5Callback);
    }

    @JvmStatic
    public static final void setIPCollection(boolean z) {
        Companion.setIPCollection(z);
    }

    @JvmStatic
    public static final void setId(String str) {
        Companion.setId(str);
    }

    public static final void setImageAccessAgreeStatusListener$lambda$15(ImageAccessAgreeStatusListener imageAccessAgreeStatusListener, boolean z) {
        if (imageAccessAgreeStatusListener != null) {
            imageAccessAgreeStatusListener.returnImageAccessAgreeStatus(z);
        }
    }

    @JvmStatic
    public static final void setInterceptOnlineService(boolean z) {
        Companion.setInterceptOnlineService(z);
    }

    @JvmStatic
    public static final void setInterceptSelfService(boolean z) {
        Companion.setInterceptSelfService(z);
    }

    @JvmStatic
    @Deprecated
    public static final void setIsNeedJumpCenterPage(boolean z) {
        Companion.setIsNeedJumpCenterPage(z);
    }

    @JvmStatic
    public static final void setLogDebugging(boolean z) {
        Companion.setLogDebugging(z);
    }

    @JvmStatic
    public static final void setLogReminder(boolean z) {
        Companion.setLogReminder(z);
    }

    public static final void setNetworkStatusListener$lambda$14(NetworkStatusListener networkStatusListener, boolean z) {
        if (networkStatusListener != null) {
            networkStatusListener.returnNetworkStatus(z);
        }
    }

    @JvmStatic
    public static final void setNetworkUserAgree(boolean z) {
        Companion.setNetworkUserAgree(z);
    }

    @JvmStatic
    public static final void setRequestMadeListener(RequestMadeCallback requestMadeCallback) {
        Companion.setRequestMadeListener(requestMadeCallback);
    }

    @JvmStatic
    public static final void setSupportLogKit(boolean z) {
        Companion.setSupportLogKit(z);
    }

    @JvmStatic
    public static final void setTestUrl(String str) {
        Companion.setTestUrl(str);
    }

    @JvmStatic
    public static final void setThemeColor(int i) {
        Companion.setThemeColor(i);
    }

    @JvmStatic
    public static final void setThirdWebDomStorageEnabled(boolean z) {
        Companion.setThirdWebDomStorageEnabled(z);
    }

    @JvmStatic
    public static final void setUiMode(int i) {
        Companion.setUiMode(i);
    }

    @JvmStatic
    public static final void setUploadListener(UploadListener uploadListener) {
        Companion.setUploadListener(uploadListener);
    }

    @JvmStatic
    public static final void setUserAccountID(String str) {
        Companion.setUserAccountID(str);
    }

    @JvmStatic
    public static final void setUserAccountName(String str) {
        Companion.setUserAccountName(str);
    }

    @JvmStatic
    public static final void setUserPrivacyBehaviorAgree(boolean z, boolean z2) {
        Companion.setUserPrivacyBehaviorAgree(z, z2);
    }

    @JvmStatic
    public static final void setWebViewDebugMode(boolean z) {
        Companion.setWebViewDebugMode(z);
    }

    @JvmStatic
    public static final void uploadFeedbackToFms(Context context, String str, String str2, String str3, Map<String, String> map, DataCallBack<String> dataCallBack) {
        Companion.uploadFeedbackToFms(context, str, str2, str3, map, dataCallBack);
    }

    public final void fbLogD(String str) {
        e8k.c(3, str);
    }

    public final void fbLogE(String str) {
        e8k.c(6, str);
    }

    public final void fbLogI(String str) {
        e8k.c(4, str);
    }

    public final void fbLogV(String str) {
        e8k.c(2, str);
    }

    public final void fbLogW(String str) {
        e8k.c(5, str);
    }

    public final Integer getCommonOrientationType() {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            return Integer.valueOf(feedbacka.feedbackd);
        }
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final Integer getLargeScreenOrientation() {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            return Integer.valueOf(feedbacka.feedbacke);
        }
        return null;
    }

    public final FeedbackHelper openFeedBackUpLog(Context context, UploadListener uploadListener) {
        Unit unit = null;
        if (!(context == null || this.feedbackApi == null)) {
            dt7 dt7 = new dt7(uploadListener);
            feedbacka.feedbacka(context, false, null, "/feedback?homeNull=true");
            LogUtil.d("HeaderInterface", "setUploadListener");
            veo.c = dt7;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedBackUpLog] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedBackUpLogWithCode(Context context, String str, UploadListener uploadListener) {
        Unit unit;
        if (context == null || this.feedbackApi == null) {
            unit = null;
        } else {
            et7 et7 = new et7(uploadListener);
            feedbacka.feedbacka(context, false, str, "/feedback?homeNull=true");
            LogUtil.d("HeaderInterface", "setUploadListener");
            veo.c = et7;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedBackUpLogWithCode] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedback(Activity activity) {
        Unit unit = null;
        if (!(activity == null || this.feedbackApi == null)) {
            feedbacka.feedbacka(activity, false, null, "/feedback?homeNull=true");
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedback] activity must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedbackRedirect(Activity activity, boolean z, String str) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            feedbacka.feedbacka(activity, z, str, "/feedback?homeNull=true");
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }

    public final FeedbackHelper openFeedbackWithCode(Activity activity, String str) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            feedbacka.feedbacka(activity, false, str, "/feedback?homeNull=true");
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackWithCode] activity must not be null");
        }
        return this;
    }

    public final FeedbackHelper setCommonOrientationType(int i) {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            feedbacka.feedbackd = i;
        }
        return this;
    }

    public final FeedbackHelper setImageAccessAgreeStatusListener(ImageAccessAgreeStatusListener imageAccessAgreeStatusListener) {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            feedbacka.feedbackc = new SoftReference<>(new feedbacka.feedbackc() { // from class: com.oplus.aiunit.vision.ct7
                @Override // com.customer.feedback.sdk.feedbacka.feedbackc
                public final void feedbacka(boolean z) {
                    FeedbackHelper.setImageAccessAgreeStatusListener$lambda$15(FeedbackHelper.ImageAccessAgreeStatusListener.this, z);
                }
            });
        }
        return this;
    }

    public final FeedbackHelper setLargeScreenOrientation(int i) {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            feedbacka.feedbacke = i;
        }
        return this;
    }

    public final FeedbackHelper setNetworkStatusListener(NetworkStatusListener networkStatusListener) {
        feedbacka feedbacka = this.feedbackApi;
        if (feedbacka != null) {
            feedbacka.feedbackb = new SoftReference<>(new feedbacka.feedbackd() { // from class: com.oplus.aiunit.vision.ft7
                @Override // com.customer.feedback.sdk.feedbacka.feedbackd
                public final void returnNetworkStatus(boolean z) {
                    FeedbackHelper.setNetworkStatusListener$lambda$14(FeedbackHelper.NetworkStatusListener.this, z);
                }
            });
        }
        return this;
    }

    public final FeedbackHelper openFeedbackRedirect(Activity activity, boolean z, String str, String str2) {
        Unit unit;
        if (activity == null || this.feedbackApi == null) {
            unit = null;
        } else {
            feedbacka.feedbacka(activity, z, str, str2);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            LogUtil.e(TAG, "[openFeedbackRedirect] context must not be null");
        }
        return this;
    }
}
