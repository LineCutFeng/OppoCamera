package com.baidu.mapapi.http.wrapper;

import android.text.TextUtils;
import com.baidu.mapapi.a;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.http.wrapper.annotation.DELETE;
import com.baidu.mapapi.http.wrapper.annotation.FileParam;
import com.baidu.mapapi.http.wrapper.annotation.GET;
import com.baidu.mapapi.http.wrapper.annotation.HttpHeader;
import com.baidu.mapapi.http.wrapper.annotation.POST;
import com.baidu.mapapi.http.wrapper.annotation.PUT;
import com.baidu.mapapi.http.wrapper.annotation.QueryString;
import com.google.common.net.HttpHeaders;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public class HttpManager {
    public static final String HTTP_DELETE = "DELETE";
    public static final String HTTP_GET = "GET";
    public static final String HTTP_POST = "POST";
    public static final String HTTP_PUT = "PUT";
    private static final String UN_SUPPORT_REQUEST_METHOD = "UN_SUPPORT_REQUEST_METHOD";
    private String host;
    private String prefix;
    private final ExecutorService threadPool;

    public HttpManager(String str) {
        this(str, "");
    }

    /* access modifiers changed from: private */
    public Class<?> getGenericReturnType(Method method) {
        Iterator<Map.Entry<String, ClassInfo>> it = ClassInfo.getType(method.getGenericReturnType()).getGenericParams().entrySet().iterator();
        if (it.hasNext()) {
            return it.next().getValue().getRawType();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void makeCommonHeader(HttpClient.HttpHeader httpHeader, Class<?> cls, String str) {
        if (httpHeader == null) {
            return;
        }
        if (cls == POST.class || cls == PUT.class) {
            httpHeader.setAccept("application/body").setCharset("UTF-8").setConnection(HttpHeaders.KEEP_ALIVE);
            if (BodyData.TYPE_URL_ENCODED.equals(str)) {
                httpHeader.setContentType("application/x-www-form-urlencoded");
            }
            if (BodyData.TYPE_FORM_DATA.equals(str)) {
                httpHeader.setContentType("multipart/form-data;boundary=bd_map_sdk_cc");
            }
            if ("json".equals(str)) {
                httpHeader.setContentType(HeaderConstant.HEAD_V_APPLICATION_JSON);
            }
        }
    }

    public <T> T getApiInstance(Class<T> cls) {
        return (T) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.baidu.mapapi.http.wrapper.HttpManager.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) {
                final HttpClient httpClient;
                Class cls2;
                String str;
                boolean z;
                final String makeJsonString;
                HttpClient httpClient2;
                Class cls3;
                int i;
                Annotation[] annotationArr;
                String str2;
                String str3;
                Iterator it;
                String str4;
                Class<?> returnType = method.getReturnType();
                if (!(returnType == AsyncResponse.class || returnType == Response.class)) {
                    return returnType.newInstance();
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                final HashMap hashMap = new HashMap();
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                String str5 = "";
                String str6 = str5;
                int i2 = 0;
                while (i2 < objArr.length && i2 < parameterAnnotations.length) {
                    Annotation[] annotationArr2 = parameterAnnotations[i2];
                    int length = annotationArr2.length;
                    int i3 = 0;
                    while (i3 < length) {
                        Annotation annotation = annotationArr2[i3];
                        if (annotation instanceof QueryString) {
                            arrayList.add(objArr[i2]);
                        }
                        if (annotation instanceof BodyData) {
                            String value = ((BodyData) annotation).value();
                            arrayList2.add(objArr[i2]);
                            str6 = value;
                        }
                        if (annotation instanceof HttpHeader) {
                            arrayList3.add(objArr[i2]);
                        }
                        if (annotation instanceof FileParam) {
                            FileParam fileParam = (FileParam) annotation;
                            str3 = str5;
                            if (fileParam.type() == 2) {
                                Iterator it2 = ((Map) objArr[i2]).entrySet().iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    if (!hashMap.containsKey(entry.getKey())) {
                                        str4 = str6;
                                        hashMap.put(entry.getKey(), new ArrayList());
                                    } else {
                                        str4 = str6;
                                    }
                                    ((List) hashMap.get(entry.getKey())).add(new FileWrapper((File) entry.getValue()));
                                    it2 = it2;
                                    str6 = str4;
                                }
                            }
                            str2 = str6;
                            if (fileParam.type() == 3) {
                                Iterator it3 = ((Map) objArr[i2]).entrySet().iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it3.next();
                                    if (!hashMap.containsKey(entry2.getKey())) {
                                        it = it3;
                                        hashMap.put(entry2.getKey(), new ArrayList());
                                    } else {
                                        it = it3;
                                    }
                                    if (entry2.getValue() != null) {
                                        File[] fileArr = (File[]) entry2.getValue();
                                        int length2 = fileArr.length;
                                        int i4 = 0;
                                        while (i4 < length2) {
                                            ((List) hashMap.get(entry2.getKey())).add(new FileWrapper(fileArr[i4]));
                                            i4++;
                                            length2 = length2;
                                            fileArr = fileArr;
                                            entry2 = entry2;
                                        }
                                        it3 = it;
                                        annotationArr2 = annotationArr2;
                                    } else {
                                        it3 = it;
                                    }
                                }
                            }
                            annotationArr = annotationArr2;
                            if (fileParam.type() == 6) {
                                for (Map.Entry entry3 : ((Map) objArr[i2]).entrySet()) {
                                    if (!hashMap.containsKey(entry3.getKey())) {
                                        hashMap.put(entry3.getKey(), new ArrayList());
                                    }
                                    ((List) hashMap.get(entry3.getKey())).add(entry3.getValue());
                                }
                            }
                            if (fileParam.type() == 7) {
                                Iterator it4 = ((Map) objArr[i2]).entrySet().iterator();
                                while (it4.hasNext()) {
                                    Map.Entry entry4 = (Map.Entry) it4.next();
                                    if (!hashMap.containsKey(entry4.getKey())) {
                                        hashMap.put(entry4.getKey(), new ArrayList());
                                    }
                                    if (entry4.getValue() != null) {
                                        FileWrapper[] fileWrapperArr = (FileWrapper[]) entry4.getValue();
                                        int length3 = fileWrapperArr.length;
                                        int i5 = 0;
                                        while (i5 < length3) {
                                            ((List) hashMap.get(entry4.getKey())).add(fileWrapperArr[i5]);
                                            i5++;
                                            length3 = length3;
                                            fileWrapperArr = fileWrapperArr;
                                        }
                                        it4 = it4;
                                    }
                                }
                            }
                            String value2 = fileParam.value();
                            if (!TextUtils.isEmpty(value2)) {
                                if (!hashMap.containsKey(value2)) {
                                    hashMap.put(value2, new ArrayList());
                                }
                                if (fileParam.type() == 0) {
                                    ((List) hashMap.get(value2)).add(new FileWrapper((File) objArr[i2]));
                                }
                                if (fileParam.type() == 1) {
                                    File[] fileArr2 = (File[]) objArr[i2];
                                    int length4 = fileArr2.length;
                                    int i6 = 0;
                                    while (i6 < length4) {
                                        ((List) hashMap.get(value2)).add(new FileWrapper(fileArr2[i6]));
                                        i6++;
                                        length4 = length4;
                                        length = length;
                                        fileArr2 = fileArr2;
                                    }
                                }
                                i = length;
                                if (fileParam.type() == 4) {
                                    ((List) hashMap.get(value2)).add((FileWrapper) objArr[i2]);
                                }
                                if (fileParam.type() == 5) {
                                    ((List) hashMap.get(value2)).addAll(Arrays.asList((FileWrapper[]) objArr[i2]));
                                }
                                i3++;
                                parameterAnnotations = parameterAnnotations;
                                str5 = str3;
                                str6 = str2;
                                annotationArr2 = annotationArr;
                                length = i;
                            }
                        } else {
                            str3 = str5;
                            str2 = str6;
                            annotationArr = annotationArr2;
                        }
                        i = length;
                        i3++;
                        parameterAnnotations = parameterAnnotations;
                        str5 = str3;
                        str6 = str2;
                        annotationArr2 = annotationArr;
                        length = i;
                    }
                    i2++;
                }
                Annotation[] annotations = method.getAnnotations();
                for (Annotation annotation2 : annotations) {
                    if (annotation2 instanceof GET) {
                        httpClient2 = new HttpClient("GET");
                        GET get = (GET) annotation2;
                        str = get.value();
                        z = get.paramsNeedEncode();
                        cls3 = GET.class;
                    } else if (annotation2 instanceof POST) {
                        httpClient2 = new HttpClient("POST");
                        POST post = (POST) annotation2;
                        str = post.value();
                        z = post.paramsNeedEncode();
                        cls3 = POST.class;
                    } else if (annotation2 instanceof PUT) {
                        httpClient2 = new HttpClient(HttpManager.HTTP_PUT);
                        PUT put = (PUT) annotation2;
                        str = put.value();
                        z = put.paramsNeedEncode();
                        cls3 = PUT.class;
                    } else if (annotation2 instanceof DELETE) {
                        httpClient2 = new HttpClient("DELETE");
                        DELETE delete = (DELETE) annotation2;
                        str = delete.value();
                        z = delete.paramsNeedEncode();
                        cls3 = DELETE.class;
                    }
                    httpClient = httpClient2;
                    cls2 = cls3;
                    break;
                }
                httpClient = null;
                cls2 = null;
                str = str5;
                z = true;
                if (cls2 != null) {
                    try {
                        final String makeQueryString = ParamsUtils.makeQueryString(arrayList.toArray());
                        if (BodyData.TYPE_URL_ENCODED.equals(str6)) {
                            makeJsonString = ParamsUtils.makeQueryString(arrayList2.toArray(), z);
                        } else if (BodyData.TYPE_FORM_DATA.equals(str6)) {
                            makeJsonString = ParamsUtils.makeFormString(arrayList2.toArray(), z);
                        } else {
                            makeJsonString = ParamsUtils.makeJsonString(arrayList2.toArray(), z);
                        }
                        final String str7 = HttpManager.this.host + HttpManager.this.prefix + str;
                        final Class genericReturnType = HttpManager.this.getGenericReturnType(method);
                        HttpClient.HttpHeader httpHeader = new HttpClient.HttpHeader();
                        HttpManager.this.makeCommonHeader(httpHeader, cls2, str6);
                        httpClient.setHeader(httpHeader.setCustom(ParamsUtils.getParamsMap(arrayList3.toArray())));
                        if (returnType == AsyncResponse.class) {
                            final AsyncResponse asyncResponse = new AsyncResponse();
                            HttpManager.this.threadPool.submit(new Runnable() { // from class: com.baidu.mapapi.http.wrapper.HttpManager.1.1
                                /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:0x0016 */
                                /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: com.baidu.mapapi.http.wrapper.HttpManager$1$1 */
                                /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: com.baidu.mapapi.http.wrapper.HttpManager$1$1 */
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r5v1, types: [com.baidu.mapapi.http.wrapper.AsyncResponse] */
                                @Override // java.lang.Runnable
                                public void run() {
                                    HttpClient.HttpResponse request = httpClient.request(str7, makeQueryString, makeJsonString, hashMap);
                                    if (request.getError() == HttpClient.HttpStateError.NO_ERROR) {
                                        try {
                                            if (genericReturnType != null) {
                                                asyncResponse.onSuccess(ParamsUtils.toObject(request.getData(), genericReturnType));
                                                return;
                                            } else {
                                                asyncResponse.onSuccess(null);
                                                return;
                                            }
                                        } catch (Exception e) {
                                            asyncResponse.onFailed(e);
                                        }
                                    } else {
                                        this = asyncResponse;
                                        this.onFailed(new Throwable(request.getError().toString()));
                                        return;
                                    }
                                    asyncResponse.onFailed(e);
                                }
                            });
                            return asyncResponse;
                        }
                        Response response = new Response();
                        HttpClient.HttpResponse request = httpClient.request(str7, makeQueryString, makeJsonString, hashMap);
                        if (request.getError() != HttpClient.HttpStateError.NO_ERROR) {
                            response.setE(new Throwable(request.getError().toString()));
                        } else if (genericReturnType != null) {
                            try {
                                response.setData(ParamsUtils.toObject(request.getData(), genericReturnType));
                            } catch (Exception e) {
                                response.setE(e);
                            }
                        }
                        return response;
                    } catch (Exception e2) {
                        if (returnType == AsyncResponse.class) {
                            AsyncResponse asyncResponse2 = new AsyncResponse();
                            asyncResponse2.onFailed(e2);
                            return asyncResponse2;
                        }
                        Response response2 = new Response();
                        response2.setE(e2);
                        return response2;
                    }
                } else if (returnType == AsyncResponse.class) {
                    AsyncResponse asyncResponse3 = new AsyncResponse();
                    asyncResponse3.onFailed(new Throwable(HttpManager.UN_SUPPORT_REQUEST_METHOD));
                    return asyncResponse3;
                } else {
                    Response response3 = new Response();
                    response3.setE(new Throwable(HttpManager.UN_SUPPORT_REQUEST_METHOD));
                    return response3;
                }
            }
        });
    }

    public HttpManager(String str, String str2) {
        this.host = "";
        this.prefix = "";
        this.threadPool = a.a();
        if (!TextUtils.isEmpty(str)) {
            this.host = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.prefix = str2;
        }
    }
}
