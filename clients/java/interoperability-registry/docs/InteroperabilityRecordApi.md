# InteroperabilityRecordApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**add3**](InteroperabilityRecordApi.md#add3) | **POST** /interoperabilityRecord | Creates a new Interoperability Record. |
| [**add8**](InteroperabilityRecordApi.md#add8) | **POST** /interoperabilityRecord/addInteroperabilityRecordBundle |  |
| [**addBulk5**](InteroperabilityRecordApi.md#addBulk5) | **POST** /interoperabilityRecord/addBulk |  |
| [**addDraftInteroperabilityRecord**](InteroperabilityRecordApi.md#addDraftInteroperabilityRecord) | **POST** /interoperabilityRecord/draft |  |
| [**auditResource1**](InteroperabilityRecordApi.md#auditResource1) | **PATCH** /interoperabilityRecord/auditResource/{prefix}/{suffix} |  |
| [**delete4**](InteroperabilityRecordApi.md#delete4) | **DELETE** /interoperabilityRecord/{prefix}/{suffix} |  |
| [**deleteDraftInteroperabilityRecord**](InteroperabilityRecordApi.md#deleteDraftInteroperabilityRecord) | **DELETE** /interoperabilityRecord/draft/{prefix}/{suffix} |  |
| [**getAll12**](InteroperabilityRecordApi.md#getAll12) | **GET** /interoperabilityRecord/all | Get all Interoperability Records |
| [**getAllBundles11**](InteroperabilityRecordApi.md#getAllBundles11) | **GET** /interoperabilityRecord/bundle/all | Get all Interoperability Record Bundles |
| [**getAllInteroperabilityRecordRelatedResources**](InteroperabilityRecordApi.md#getAllInteroperabilityRecordRelatedResources) | **GET** /interoperabilityRecord/relatedResources/{prefix}/{suffix} | Returns the Related Resources of a specific Interoperability Record given its id. |
| [**getDraftInteroperabilityRecord**](InteroperabilityRecordApi.md#getDraftInteroperabilityRecord) | **GET** /interoperabilityRecord/draft/{prefix}/{suffix} |  |
| [**getInteroperabilityRecord**](InteroperabilityRecordApi.md#getInteroperabilityRecord) | **GET** /interoperabilityRecord/{prefix}/{suffix} | Returns the Interoperability Record with the given id. |
| [**getInteroperabilityRecordBundle**](InteroperabilityRecordApi.md#getInteroperabilityRecordBundle) | **GET** /interoperabilityRecord/bundle/{prefix}/{suffix} |  |
| [**getInteroperabilityRecordsByProvider**](InteroperabilityRecordApi.md#getInteroperabilityRecordsByProvider) | **GET** /interoperabilityRecord/byProvider/{prefix}/{suffix} |  |
| [**getMyDraftInteroperabilityRecords**](InteroperabilityRecordApi.md#getMyDraftInteroperabilityRecords) | **GET** /interoperabilityRecord/draft/getMyDraftInteroperabilityRecords |  |
| [**getMyInteroperabilityRecords**](InteroperabilityRecordApi.md#getMyInteroperabilityRecords) | **GET** /interoperabilityRecord/getMyInteroperabilityRecords |  |
| [**loggingInfoHistory3**](InteroperabilityRecordApi.md#loggingInfoHistory3) | **GET** /interoperabilityRecord/loggingInfoHistory/{prefix}/{suffix} |  |
| [**setActive3**](InteroperabilityRecordApi.md#setActive3) | **PATCH** /interoperabilityRecord/publish/{prefix}/{suffix} |  |
| [**suspendInteroperabilityRecord**](InteroperabilityRecordApi.md#suspendInteroperabilityRecord) | **PUT** /interoperabilityRecord/suspend | Suspends a specific Interoperability Record. |
| [**transformToInteroperabilityRecord**](InteroperabilityRecordApi.md#transformToInteroperabilityRecord) | **PUT** /interoperabilityRecord/draft/transform |  |
| [**update4**](InteroperabilityRecordApi.md#update4) | **PUT** /interoperabilityRecord | Updates the InteroperabilityRecord with the given id. |
| [**update5**](InteroperabilityRecordApi.md#update5) | **PUT** /interoperabilityRecord/updateInteroperabilityRecordBundle |  |
| [**updateDraftInteroperabilityRecord**](InteroperabilityRecordApi.md#updateDraftInteroperabilityRecord) | **PUT** /interoperabilityRecord/draft |  |
| [**validate4**](InteroperabilityRecordApi.md#validate4) | **POST** /interoperabilityRecord/validate | Validates the Interoperability Record without actually changing the repository. |
| [**verify**](InteroperabilityRecordApi.md#verify) | **PATCH** /interoperabilityRecord/verify/{prefix}/{suffix} |  |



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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.add3(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#add3");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecordBundle interoperabilityRecordBundle = new InteroperabilityRecordBundle(); // InteroperabilityRecordBundle | 
        try {
            InteroperabilityRecordBundle result = apiInstance.add8(interoperabilityRecordBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#add8");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        List<InteroperabilityRecordBundle> interoperabilityRecordBundle = Arrays.asList(); // List<InteroperabilityRecordBundle> | 
        try {
            apiInstance.addBulk5(interoperabilityRecordBundle);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#addBulk5");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.addDraftInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#addDraftInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "catalogueId_example"; // String | 
        String actionType = "REGISTERED"; // String | 
        String comment = "comment_example"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.auditResource1(prefix, suffix, catalogueId, actionType, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#auditResource1");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecord result = apiInstance.delete4(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#delete4");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            InteroperabilityRecord result = apiInstance.deleteDraftInteroperabilityRecord(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#deleteDraftInteroperabilityRecord");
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


## getAll12

> PagingInteroperabilityRecord getAll12(suspended, keyword, from, quantity, sort, order, catalogue)

Get all Interoperability Records

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        Boolean suspended = false; // Boolean | Suspended
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingInteroperabilityRecord result = apiInstance.getAll12(suspended, keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getAll12");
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
| **suspended** | **Boolean**| Suspended | [optional] [default to false] |
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |
| **catalogue** | **String**| Catalogue ID | [optional] |

### Return type

[**PagingInteroperabilityRecord**](PagingInteroperabilityRecord.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getAllBundles11

> PagingInteroperabilityRecordBundle getAllBundles11(suspended, keyword, from, quantity, sort, order, catalogue)

Get all Interoperability Record Bundles

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        Boolean suspended = false; // Boolean | Suspended
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingInteroperabilityRecordBundle result = apiInstance.getAllBundles11(suspended, keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getAllBundles11");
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
| **suspended** | **Boolean**| Suspended | [optional] [default to false] |
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |
| **catalogue** | **String**| Catalogue ID | [optional] |

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getAllInteroperabilityRecordRelatedResources

> List&lt;String&gt; getAllInteroperabilityRecordRelatedResources(prefix, suffix)

Returns the Related Resources of a specific Interoperability Record given its id.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            List<String> result = apiInstance.getAllInteroperabilityRecordRelatedResources(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getAllInteroperabilityRecordRelatedResources");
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

**List&lt;String&gt;**

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getDraftInteroperabilityRecord

> InteroperabilityRecord getDraftInteroperabilityRecord(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            InteroperabilityRecord result = apiInstance.getDraftInteroperabilityRecord(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getDraftInteroperabilityRecord");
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


## getInteroperabilityRecord

> InteroperabilityRecord getInteroperabilityRecord(prefix, suffix, catalogueId)

Returns the Interoperability Record with the given id.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecord result = apiInstance.getInteroperabilityRecord(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getInteroperabilityRecord");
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


## getInteroperabilityRecordBundle

> InteroperabilityRecordBundle getInteroperabilityRecordBundle(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.getInteroperabilityRecordBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getInteroperabilityRecordBundle");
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


## getInteroperabilityRecordsByProvider

> PagingInteroperabilityRecordBundle getInteroperabilityRecordsByProvider(prefix, suffix, catalogueId, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            PagingInteroperabilityRecordBundle result = apiInstance.getInteroperabilityRecordsByProvider(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getInteroperabilityRecordsByProvider");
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
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |

### Return type

[**PagingInteroperabilityRecordBundle**](PagingInteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getMyDraftInteroperabilityRecords

> List&lt;InteroperabilityRecordBundle&gt; getMyDraftInteroperabilityRecords()



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        try {
            List<InteroperabilityRecordBundle> result = apiInstance.getMyDraftInteroperabilityRecords();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getMyDraftInteroperabilityRecords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**List&lt;InteroperabilityRecordBundle&gt;**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getMyInteroperabilityRecords

> List&lt;InteroperabilityRecordBundle&gt; getMyInteroperabilityRecords()



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        try {
            List<InteroperabilityRecordBundle> result = apiInstance.getMyInteroperabilityRecords();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#getMyInteroperabilityRecords");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

This endpoint does not need any parameter.

### Return type

[**List&lt;InteroperabilityRecordBundle&gt;**](InteroperabilityRecordBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## loggingInfoHistory3

> PagingLoggingInfo loggingInfoHistory3(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            PagingLoggingInfo result = apiInstance.loggingInfoHistory3(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#loggingInfoHistory3");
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

[**PagingLoggingInfo**](PagingLoggingInfo.md)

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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        try {
            InteroperabilityRecordBundle result = apiInstance.setActive3(prefix, suffix, active);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#setActive3");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String interoperabilityRecordId = "interoperabilityRecordId_example"; // String | 
        String catalogueId = "catalogueId_example"; // String | 
        Boolean suspend = true; // Boolean | 
        try {
            InteroperabilityRecordBundle result = apiInstance.suspendInteroperabilityRecord(interoperabilityRecordId, catalogueId, suspend);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#suspendInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.transformToInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#transformToInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.update4(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#update4");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecordBundle interoperabilityRecordBundle = new InteroperabilityRecordBundle(); // InteroperabilityRecordBundle | 
        try {
            InteroperabilityRecordBundle result = apiInstance.update5(interoperabilityRecordBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#update5");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            InteroperabilityRecord result = apiInstance.updateDraftInteroperabilityRecord(interoperabilityRecord);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#updateDraftInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        InteroperabilityRecord interoperabilityRecord = new InteroperabilityRecord(); // InteroperabilityRecord | 
        try {
            apiInstance.validate4(interoperabilityRecord);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#validate4");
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
import org.openapitools.client.api.InteroperabilityRecordApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordApi apiInstance = new InteroperabilityRecordApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        String status = "status_example"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.verify(prefix, suffix, active, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordApi#verify");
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

