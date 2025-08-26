# InteroperabilityRecordWriteApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**add3**](InteroperabilityRecordWriteApi.md#add3) | **POST** /interoperabilityRecord | Creates a new Interoperability Record. |
| [**add8**](InteroperabilityRecordWriteApi.md#add8) | **POST** /interoperabilityRecord/addInteroperabilityRecordBundle |  |
| [**addBulk5**](InteroperabilityRecordWriteApi.md#addBulk5) | **POST** /interoperabilityRecord/addBulk |  |
| [**addDraftInteroperabilityRecord**](InteroperabilityRecordWriteApi.md#addDraftInteroperabilityRecord) | **POST** /interoperabilityRecord/draft |  |
| [**auditResource1**](InteroperabilityRecordWriteApi.md#auditResource1) | **PATCH** /interoperabilityRecord/auditResource/{prefix}/{suffix} |  |
| [**delete4**](InteroperabilityRecordWriteApi.md#delete4) | **DELETE** /interoperabilityRecord/{prefix}/{suffix} |  |
| [**deleteDraftInteroperabilityRecord**](InteroperabilityRecordWriteApi.md#deleteDraftInteroperabilityRecord) | **DELETE** /interoperabilityRecord/draft/{prefix}/{suffix} |  |
| [**setActive3**](InteroperabilityRecordWriteApi.md#setActive3) | **PATCH** /interoperabilityRecord/publish/{prefix}/{suffix} |  |
| [**suspendInteroperabilityRecord**](InteroperabilityRecordWriteApi.md#suspendInteroperabilityRecord) | **PUT** /interoperabilityRecord/suspend | Suspends a specific Interoperability Record. |
| [**transformToInteroperabilityRecord**](InteroperabilityRecordWriteApi.md#transformToInteroperabilityRecord) | **PUT** /interoperabilityRecord/draft/transform |  |
| [**update4**](InteroperabilityRecordWriteApi.md#update4) | **PUT** /interoperabilityRecord | Updates the InteroperabilityRecord with the given id. |
| [**update5**](InteroperabilityRecordWriteApi.md#update5) | **PUT** /interoperabilityRecord/updateInteroperabilityRecordBundle |  |
| [**updateDraftInteroperabilityRecord**](InteroperabilityRecordWriteApi.md#updateDraftInteroperabilityRecord) | **PUT** /interoperabilityRecord/draft |  |
| [**validate4**](InteroperabilityRecordWriteApi.md#validate4) | **POST** /interoperabilityRecord/validate | Validates the Interoperability Record without actually changing the repository. |
| [**verify**](InteroperabilityRecordWriteApi.md#verify) | **PATCH** /interoperabilityRecord/verify/{prefix}/{suffix} |  |



## add3

> InteroperabilityRecord add3(interoperabilityRecord)

Creates a new Interoperability Record.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.add3(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#add3");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## add8

> InteroperabilityRecordBundle add8(interoperabilityRecordBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecordBundle interoperabilityRecordBundle = new InteroperabilityRecordBundle(); // InteroperabilityRecordBundle | 
        try {
            InteroperabilityRecordBundle result = apiInstance.add8(interoperabilityRecordBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#add8");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecordBundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## addBulk5

> addBulk5(interoperabilityRecordBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        List<InteroperabilityRecordBundle> interoperabilityRecordBundle = Arrays.asList(); // List<InteroperabilityRecordBundle> | 
        try {
            apiInstance.addBulk5(interoperabilityRecordBundle);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#addBulk5");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecordBundle** | [**List&lt;InteroperabilityRecordBundle&gt;**](InteroperabilityRecordBundle.md)|  | |

### Return type

null (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## addDraftInteroperabilityRecord

> InteroperabilityRecord addDraftInteroperabilityRecord(interoperabilityRecord)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.addDraftInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#addDraftInteroperabilityRecord");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## auditResource1

> InteroperabilityRecordBundle auditResource1(prefix, suffix, catalogueId, actionType, comment)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "catalogueId_example"; // String | 
        String actionType = "REGISTERED"; // String | 
        String comment = "comment_example"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.auditResource1(prefix, suffix, catalogueId, actionType, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#auditResource1");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **catalogueId** | **String**|  | |
| **actionType** | **String**|  | [enum: REGISTERED, APPROVED, REJECTED, UPDATED, UPDATED_VERSION, ACTIVATED, DEACTIVATED, SUSPENDED, UNSUSPENDED, VALID, INVALID, CREATED, MOVED] |
| **comment** | **String**|  | [optional] |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## delete4

> InteroperabilityRecord delete4(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecord result = apiInstance.delete4(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#delete4");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **catalogueId** | **String**|  | [optional] [default to eosc] |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## deleteDraftInteroperabilityRecord

> InteroperabilityRecord deleteDraftInteroperabilityRecord(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            InteroperabilityRecord result = apiInstance.deleteDraftInteroperabilityRecord(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#deleteDraftInteroperabilityRecord");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## setActive3

> InteroperabilityRecordBundle setActive3(prefix, suffix, active)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        try {
            InteroperabilityRecordBundle result = apiInstance.setActive3(prefix, suffix, active);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#setActive3");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **active** | **Boolean**|  | |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## suspendInteroperabilityRecord

> InteroperabilityRecordBundle suspendInteroperabilityRecord(interoperabilityRecordId, catalogueId, suspend)

Suspends a specific Interoperability Record.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String interoperabilityRecordId = "interoperabilityRecordId_example"; // String | 
        String catalogueId = "catalogueId_example"; // String | 
        Boolean suspend = true; // Boolean | 
        try {
            InteroperabilityRecordBundle result = apiInstance.suspendInteroperabilityRecord(interoperabilityRecordId, catalogueId, suspend);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#suspendInteroperabilityRecord");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecordId** | **String**|  | |
| **catalogueId** | **String**|  | |
| **suspend** | **Boolean**|  | |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## transformToInteroperabilityRecord

> InteroperabilityRecord transformToInteroperabilityRecord(interoperabilityRecord)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.transformToInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#transformToInteroperabilityRecord");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## update4

> InteroperabilityRecord update4(interoperabilityRecord)

Updates the InteroperabilityRecord with the given id.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.update4(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#update4");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## update5

> InteroperabilityRecordBundle update5(interoperabilityRecordBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecordBundle interoperabilityRecordBundle = new InteroperabilityRecordBundle(); // InteroperabilityRecordBundle | 
        try {
            InteroperabilityRecordBundle result = apiInstance.update5(interoperabilityRecordBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#update5");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecordBundle** | [**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)|  | |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## updateDraftInteroperabilityRecord

> InteroperabilityRecord updateDraftInteroperabilityRecord(interoperabilityRecord)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.updateDraftInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#updateDraftInteroperabilityRecord");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

[**InteroperabilityRecord**](InteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## validate4

> validate4(interoperabilityRecord)

Validates the Interoperability Record without actually changing the repository.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            apiInstance.validate4(interoperabilityRecord);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#validate4");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **interoperabilityRecord** | [**InteroperabilityRecord**](InteroperabilityRecord.md)|  | |

### Return type

null (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## verify

> InteroperabilityRecordBundle verify(prefix, suffix, active, status)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordWriteApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordWriteApi apiInstance = new InteroperabilityRecordWriteApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        String status = "status_example"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.verify(prefix, suffix, active, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordWriteApi#verify");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **prefix** | **String**| The left part of the ID before the &#39;/&#39; | |
| **suffix** | **String**| The right part of the ID after the &#39;/&#39; | |
| **active** | **Boolean**|  | [optional] |
| **status** | **String**|  | [optional] |

### Return type

[**InteroperabilityRecordBundle**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |

