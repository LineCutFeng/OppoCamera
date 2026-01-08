package com.heytap.nearx.cloudconfig.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.Env;
import com.heytap.nearx.cloudconfig.bean.Okio_api_250Kt;
import com.heytap.nearx.cloudconfig.stat.TaskStat;
import com.meicam.sdk.NvsFxDescription;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.zm7;
import com.oplus.backup.sdk.common.utils.Constants;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import okio.BufferedSink;
import okio.Source;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: Utils.kt */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\u001a\u0012\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0010\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u001aE\u0010\u0017\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018\u001a=\u0010\u0017\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0019\u001a5\u0010\u001a\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001b\u001a?\u0010\u001a\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001c\u001a\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001e\u001a\u0016\u0010 \u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u001e\u001a\u001e\u0010%\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#\u001a(\u0010+\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0010\u001a(\u0010-\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020&2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0010\u001a6\u00100\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010.\u001a\u0004\u0018\u00010&2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\bH\u0002\u001a\u000e\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u0010\u001a\u0018\u00105\u001a\u00020&2\u0006\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020&H\u0002\u001a\u0006\u00106\u001a\u00020\b\u001a\n\u00102\u001a\u00020\u0010*\u000207\u001a\u001c\u0010;\u001a\u00020\b*\u0002072\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u000109\u001a\u000e\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<\u001a\u0010\u0010?\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020<¨\u0006@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", NotificationCompat.CATEGORY_SERVICE, "", "validateServiceInterface", "Ljava/lang/reflect/Type;", "type", "getRawType", "", "hasUnresolvableType", "Ljava/lang/reflect/Method;", "method", "", "cause", "", "p", "", "message", "", "", Constants.MessagerConstants.ARGS_KEY, "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "parameterError", "(Ljava/lang/reflect/Method;Ljava/lang/Throwable;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "methodError", "(Ljava/lang/reflect/Method;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;", "index", "Ljava/lang/reflect/ParameterizedType;", "getParameterUpperBound", "getParameterLowerBound", "Lcom/heytap/nearx/cloudconfig/Env;", "env", "Lcom/oplus/aiunit/vision/j0c;", "logger", "configError", "", "data", "publicKey", "keySize", "transformation", "encryptRSA", "privateKey", "decryptRSA", "key", "isEncrypt", "rsaTemplate", "text", "md5", "prefix", "suffix", "joins", "isMainThread", "Ljava/io/File;", "unZipDir", "Lcom/heytap/nearx/cloudconfig/stat/TaskStat;", "stat", "unzip", "Landroid/content/Context;", "context", "isConnectNet", "getStorageContext", "com.heytap.nearx.cloudconfig"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class UtilsKt {
    public static final void configError(String str, Env env, j0c j0c) {
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(env, "env");
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        if (env == Env.TEST) {
            throw new IllegalArgumentException(str);
        } else if (env == Env.RELEASE) {
            j0c.d(j0c, "ConfigError", str, null, 12);
        }
    }

    public static final byte[] decryptRSA(byte[] bArr, byte[] bArr2, int i, String str) {
        Intrinsics.checkParameterIsNotNull(bArr, "data");
        Intrinsics.checkParameterIsNotNull(bArr2, "privateKey");
        Intrinsics.checkParameterIsNotNull(str, "transformation");
        return rsaTemplate(bArr, bArr2, i, str, false);
    }

    public static final byte[] encryptRSA(byte[] bArr, byte[] bArr2, int i, String str) {
        Intrinsics.checkParameterIsNotNull(bArr, "data");
        Intrinsics.checkParameterIsNotNull(bArr2, "publicKey");
        Intrinsics.checkParameterIsNotNull(str, "transformation");
        return rsaTemplate(bArr, bArr2, i, str, true);
    }

    public static final Type getParameterLowerBound(int i, ParameterizedType parameterizedType) {
        Intrinsics.checkParameterIsNotNull(parameterizedType, "type");
        Type type = parameterizedType.getActualTypeArguments()[i];
        if (type instanceof WildcardType) {
            Type type2 = ((WildcardType) type).getLowerBounds()[0];
            Intrinsics.checkExpressionValueIsNotNull(type2, "paramType.lowerBounds[0]");
            return type2;
        }
        Intrinsics.checkExpressionValueIsNotNull(type, NvsFxDescription.ParamInfoObject.PARAM_TYPE);
        return type;
    }

    public static final Type getParameterUpperBound(int i, ParameterizedType parameterizedType) {
        Intrinsics.checkParameterIsNotNull(parameterizedType, "type");
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (i < 0 || i >= actualTypeArguments.length) {
            StringBuilder a2 = be8.a("Index ", i, " not in range [0,");
            a2.append(actualTypeArguments.length);
            a2.append(") for ");
            a2.append(parameterizedType);
            throw new IllegalArgumentException(a2.toString());
        }
        Type type = actualTypeArguments[i];
        if (type instanceof WildcardType) {
            Type type2 = ((WildcardType) type).getUpperBounds()[0];
            Intrinsics.checkExpressionValueIsNotNull(type2, "paramType.upperBounds[0]");
            return type2;
        }
        Intrinsics.checkExpressionValueIsNotNull(type, NvsFxDescription.ParamInfoObject.PARAM_TYPE);
        return type;
    }

    public static final Class<?> getRawType(Type type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Objects.requireNonNull(type, "type == null");
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (!(rawType instanceof Class)) {
                rawType = null;
            }
            Class<?> cls = (Class) rawType;
            if (cls != null) {
                return cls;
            }
            throw new IllegalArgumentException();
        } else if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.checkExpressionValueIsNotNull(genericComponentType, "componentType");
            return Array.newInstance(getRawType(genericComponentType), 0).getClass();
        } else if (type instanceof TypeVariable) {
            return Object.class;
        } else {
            if (type instanceof WildcardType) {
                Type type2 = ((WildcardType) type).getUpperBounds()[0];
                Intrinsics.checkExpressionValueIsNotNull(type2, "type.upperBounds[0]");
                return getRawType(type2);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + type.getClass().getName());
        }
    }

    public static final Context getStorageContext(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (AppInfoUtil.INSTANCE.isFBEVersion()) {
            return context.createDeviceProtectedStorageContext();
        }
        return context.getApplicationContext();
    }

    public static final boolean hasUnresolvableType(Type type) {
        String str;
        if (type instanceof Class) {
            return false;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            if (parameterizedType == null) {
                Intrinsics.throwNpe();
            }
            for (Type type2 : parameterizedType.getActualTypeArguments()) {
                if (hasUnresolvableType(type2)) {
                    return true;
                }
            }
            return false;
        } else if (type instanceof GenericArrayType) {
            return hasUnresolvableType(((GenericArrayType) type).getGenericComponentType());
        } else {
            if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
                return true;
            }
            if (type == null) {
                str = "null";
            } else {
                str = type.getClass().getName();
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + str);
        }
    }

    public static final boolean isConnectNet(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            if (systemService != null) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return false;
                }
                if (activeNetworkInfo.isAvailable() || activeNetworkInfo.isConnected()) {
                    return true;
                }
                return false;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Exception e) {
            LogUtils.INSTANCE.w("Utils", "isConnectNet", e, new Object[0]);
            return false;
        }
    }

    public static final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper());
    }

    private static final byte[] joins(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static final String md5(String str) {
        Intrinsics.checkParameterIsNotNull(str, "text");
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            Intrinsics.checkExpressionValueIsNotNull(instance, "MessageDigest.getInstance(\"MD5\")");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] digest = instance.digest(bytes);
            Intrinsics.checkExpressionValueIsNotNull(digest, "instance.digest(text.toByteArray())");
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            String stringBuffer2 = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(stringBuffer2, "sb.toString()");
            return stringBuffer2;
        } catch (NoSuchAlgorithmException e) {
            LogUtils logUtils = LogUtils.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "MD5Error";
            }
            logUtils.w("Utils", message, e, new Object[0]);
            return "";
        }
    }

    public static final RuntimeException methodError(Method method, String str, Object... objArr) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(objArr, Constants.MessagerConstants.ARGS_KEY);
        return methodError(method, null, str, objArr);
    }

    public static final RuntimeException parameterError(Method method, Throwable th, int i, String str, Object... objArr) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(th, "cause");
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(objArr, Constants.MessagerConstants.ARGS_KEY);
        return methodError(method, th, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    private static final byte[] rsaTemplate(byte[] bArr, byte[] bArr2, int i, String str, boolean z) {
        Key key;
        int i2;
        if (!(bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0)) {
            String str2 = "rsaTemplateError";
            try {
                if (z) {
                    key = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr2));
                } else {
                    key = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(bArr2));
                }
                if (key == null) {
                    return null;
                }
                Cipher instance = Cipher.getInstance(str);
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                instance.init(i2, key);
                int length = bArr.length;
                int i3 = i / 8;
                if (z) {
                    if (str != null) {
                        String lowerCase = str.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (StringsKt__StringsJVMKt.endsWith$default(lowerCase, "pkcs1padding", false, 2, null)) {
                            i3 -= 11;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                int i4 = length / i3;
                if (i4 <= 0) {
                    return instance.doFinal(bArr);
                }
                byte[] bArr3 = new byte[0];
                byte[] bArr4 = new byte[i3];
                int i5 = 0;
                for (int i6 = 0; i6 < i4; i6++) {
                    System.arraycopy(bArr, i5, bArr4, 0, i3);
                    byte[] doFinal = instance.doFinal(bArr4);
                    Intrinsics.checkExpressionValueIsNotNull(doFinal, "cipher.doFinal(buff)");
                    bArr3 = joins(bArr3, doFinal);
                    i5 += i3;
                }
                if (i5 == length) {
                    return bArr3;
                }
                int i7 = length - i5;
                byte[] bArr5 = new byte[i7];
                System.arraycopy(bArr, i5, bArr5, 0, i7);
                byte[] doFinal2 = instance.doFinal(bArr5);
                Intrinsics.checkExpressionValueIsNotNull(doFinal2, "cipher.doFinal(buff)");
                return joins(bArr3, doFinal2);
            } catch (InvalidKeyException e) {
                LogUtils logUtils = LogUtils.INSTANCE;
                String message = e.getMessage();
                if (message != null) {
                    str2 = message;
                }
                logUtils.w("Utils", str2, e, new Object[0]);
            } catch (NoSuchAlgorithmException e2) {
                LogUtils logUtils2 = LogUtils.INSTANCE;
                String message2 = e2.getMessage();
                if (message2 != null) {
                    str2 = message2;
                }
                logUtils2.w("Utils", str2, e2, new Object[0]);
            } catch (InvalidKeySpecException e3) {
                LogUtils logUtils3 = LogUtils.INSTANCE;
                String message3 = e3.getMessage();
                if (message3 != null) {
                    str2 = message3;
                }
                logUtils3.w("Utils", str2, e3, new Object[0]);
            } catch (BadPaddingException e4) {
                LogUtils logUtils4 = LogUtils.INSTANCE;
                String message4 = e4.getMessage();
                if (message4 != null) {
                    str2 = message4;
                }
                logUtils4.w("Utils", str2, e4, new Object[0]);
            } catch (IllegalBlockSizeException e5) {
                LogUtils logUtils5 = LogUtils.INSTANCE;
                String message5 = e5.getMessage();
                if (message5 != null) {
                    str2 = message5;
                }
                logUtils5.w("Utils", str2, e5, new Object[0]);
            } catch (NoSuchPaddingException e6) {
                LogUtils logUtils6 = LogUtils.INSTANCE;
                String message6 = e6.getMessage();
                if (message6 != null) {
                    str2 = message6;
                }
                logUtils6.w("Utils", str2, e6, new Object[0]);
            }
        }
        return null;
    }

    public static final boolean unzip(File file, File file2, TaskStat taskStat) {
        Intrinsics.checkParameterIsNotNull(file, "$this$unzip");
        Intrinsics.checkParameterIsNotNull(file2, "unZipDir");
        try {
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry zipEntry = (ZipEntry) entries.nextElement();
                InputStream inputStream = zipFile.getInputStream(zipEntry);
                Intrinsics.checkExpressionValueIsNotNull(inputStream, "inputStream");
                Source source = Okio_api_250Kt.toSource(inputStream);
                StringBuilder sb = new StringBuilder();
                sb.append(file2.getAbsolutePath());
                sb.append(File.separator);
                Intrinsics.checkExpressionValueIsNotNull(zipEntry, "nextElement");
                sb.append(zipEntry.getName());
                File file3 = new File(sb.toString());
                String canonicalPath = file3.getCanonicalPath();
                Intrinsics.checkExpressionValueIsNotNull(canonicalPath, "it.canonicalPath");
                String canonicalPath2 = file2.getCanonicalPath();
                Intrinsics.checkExpressionValueIsNotNull(canonicalPath2, "unZipDir.canonicalPath");
                if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath, canonicalPath2, false, 2, null)) {
                    BufferedSink buffer = Okio_api_250Kt.toBuffer(Okio_api_250Kt.toSink(file3));
                    buffer.write(Okio_api_250Kt.toBuffer(source).readByteArray());
                    buffer.flush();
                    buffer.close();
                }
                source.close();
                inputStream.close();
            }
            zipFile.close();
            return true;
        } catch (Exception e) {
            if (taskStat != null) {
                TaskStat.setStep$default(taskStat, -7, null, 2, null);
            }
            if (taskStat == null) {
                return false;
            }
            taskStat.onException(e);
            return false;
        }
    }

    public static final <T> void validateServiceInterface(Class<T> cls) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(cls, NotificationCompat.CATEGORY_SERVICE);
        if (cls.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            Intrinsics.checkExpressionValueIsNotNull(interfaces, "service.interfaces");
            if (interfaces.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
            }
            return;
        }
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public static final RuntimeException methodError(Method method, Throwable th, String str, Object... objArr) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(objArr, Constants.MessagerConstants.ARGS_KEY);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
        Intrinsics.checkExpressionValueIsNotNull(format, "java.lang.String.format(format, *args)");
        StringBuilder b = zm7.b(format, "\n    for method ");
        Class<?> declaringClass = method.getDeclaringClass();
        Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
        b.append(declaringClass.getSimpleName());
        b.append(".");
        b.append(method.getName());
        return new IllegalArgumentException(b.toString(), th);
    }

    public static final RuntimeException parameterError(Method method, int i, String str, Object... objArr) {
        Intrinsics.checkParameterIsNotNull(method, "method");
        Intrinsics.checkParameterIsNotNull(str, "message");
        Intrinsics.checkParameterIsNotNull(objArr, Constants.MessagerConstants.ARGS_KEY);
        return methodError(method, str + " (parameter #" + (i + 1) + ")", objArr);
    }

    public static final String md5(File file) {
        Intrinsics.checkParameterIsNotNull(file, "$this$md5");
        Source source = Okio_api_250Kt.toSource(file);
        String hex = Okio_api_250Kt.toBuffer(source).readByteString().md5().hex();
        source.close();
        return hex;
    }
}
