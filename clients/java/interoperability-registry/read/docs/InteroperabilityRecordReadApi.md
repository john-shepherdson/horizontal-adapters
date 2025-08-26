# InteroperabilityRecordReadApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAll12**](InteroperabilityRecordReadApi.md#getAll12) | **GET** /interoperabilityRecord/all | Get all Interoperability Records |
| [**getAllBundles11**](InteroperabilityRecordReadApi.md#getAllBundles11) | **GET** /interoperabilityRecord/bundle/all | Get all Interoperability Record Bundles |
| [**getAllInteroperabilityRecordRelatedResources**](InteroperabilityRecordReadApi.md#getAllInteroperabilityRecordRelatedResources) | **GET** /interoperabilityRecord/relatedResources/{prefix}/{suffix} | Returns the Related Resources of a specific Interoperability Record given its id. |
| [**getDraftInteroperabilityRecord**](InteroperabilityRecordReadApi.md#getDraftInteroperabilityRecord) | **GET** /interoperabilityRecord/draft/{prefix}/{suffix} |  |
| [**getInteroperabilityRecord**](InteroperabilityRecordReadApi.md#getInteroperabilityRecord) | **GET** /interoperabilityRecord/{prefix}/{suffix} | Returns the Interoperability Record with the given id. |
| [**getInteroperabilityRecordBundle**](InteroperabilityRecordReadApi.md#getInteroperabilityRecordBundle) | **GET** /interoperabilityRecord/bundle/{prefix}/{suffix} |  |
| [**getInteroperabilityRecordsByProvider**](InteroperabilityRecordReadApi.md#getInteroperabilityRecordsByProvider) | **GET** /interoperabilityRecord/byProvider/{prefix}/{suffix} |  |
| [**getMyDraftInteroperabilityRecords**](InteroperabilityRecordReadApi.md#getMyDraftInteroperabilityRecords) | **GET** /interoperabilityRecord/draft/getMyDraftInteroperabilityRecords |  |
| [**getMyInteroperabilityRecords**](InteroperabilityRecordReadApi.md#getMyInteroperabilityRecords) | **GET** /interoperabilityRecord/getMyInteroperabilityRecords |  |
| [**loggingInfoHistory3**](InteroperabilityRecordReadApi.md#loggingInfoHistory3) | **GET** /interoperabilityRecord/loggingInfoHistory/{prefix}/{suffix} |  |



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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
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
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getAll12");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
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
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getAllBundles11");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            List<String> result = apiInstance.getAllInteroperabilityRecordRelatedResources(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getAllInteroperabilityRecordRelatedResources");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            InteroperabilityRecord result = apiInstance.getDraftInteroperabilityRecord(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getDraftInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecord result = apiInstance.getInteroperabilityRecord(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getInteroperabilityRecord");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            InteroperabilityRecordBundle result = apiInstance.getInteroperabilityRecordBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getInteroperabilityRecordBundle");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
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
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getInteroperabilityRecordsByProvider");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        try {
            List<InteroperabilityRecordBundle> result = apiInstance.getMyDraftInteroperabilityRecords();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getMyDraftInteroperabilityRecords");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        try {
            List<InteroperabilityRecordBundle> result = apiInstance.getMyInteroperabilityRecords();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#getMyInteroperabilityRecords");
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
import org.openapitools.client.api.InteroperabilityRecordReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        InteroperabilityRecordReadApi apiInstance = new InteroperabilityRecordReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            PagingLoggingInfo result = apiInstance.loggingInfoHistory3(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling InteroperabilityRecordReadApi#loggingInfoHistory3");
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

