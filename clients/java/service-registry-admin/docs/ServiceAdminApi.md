# ServiceAdminApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addBulk2**](ServiceAdminApi.md#addBulk2) | **POST** /service/addBulk |  |
| [**addBundle**](ServiceAdminApi.md#addBundle) | **POST** /service/bundle |  |
| [**auditService**](ServiceAdminApi.md#auditService) | **PATCH** /service/auditResource/{prefix}/{suffix} |  |
| [**changeProvider1**](ServiceAdminApi.md#changeProvider1) | **POST** /service/changeProvider |  |
| [**deleteBundle**](ServiceAdminApi.md#deleteBundle) | **DELETE** /service/bundle/{prefix}/{suffix} |  |
| [**getAllBundles**](ServiceAdminApi.md#getAllBundles) | **GET** /service/bundle/all |  |
| [**getAllServicesForAdminPage**](ServiceAdminApi.md#getAllServicesForAdminPage) | **GET** /service/adminPage/all |  |
| [**getRandomResources1**](ServiceAdminApi.md#getRandomResources1) | **GET** /service/randomResources |  |
| [**pendingTemplates1**](ServiceAdminApi.md#pendingTemplates1) | **GET** /service/pending/all |  |
| [**sendEmailNotificationsToProvidersWithOutdatedResources1**](ServiceAdminApi.md#sendEmailNotificationsToProvidersWithOutdatedResources1) | **GET** /service/sendEmailForOutdatedResource/{prefix}/{suffix} |  |
| [**suspendService**](ServiceAdminApi.md#suspendService) | **PUT** /service/suspend | Suspends a specific Service. |
| [**updateBundle**](ServiceAdminApi.md#updateBundle) | **PUT** /service/bundle |  |
| [**verifyResource**](ServiceAdminApi.md#verifyResource) | **PATCH** /service/verifyResource/{prefix}/{suffix} |  |



## addBulk2

> addBulk2(serviceBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        List<ServiceBundle> serviceBundle = Arrays.asList(); // List<ServiceBundle> | 
        try {
            apiInstance.addBulk2(serviceBundle);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#addBulk2");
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
| **serviceBundle** | [**List&lt;ServiceBundle&gt;**](ServiceBundle.md)|  | |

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


## addBundle

> ServiceBundle addBundle(serviceBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        ServiceBundle serviceBundle = new ServiceBundle(); // ServiceBundle | 
        try {
            ServiceBundle result = apiInstance.addBundle(serviceBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#addBundle");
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
| **serviceBundle** | [**ServiceBundle**](ServiceBundle.md)|  | |

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## auditService

> ServiceBundle auditService(prefix, suffix, catalogueId, actionType, comment)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "catalogueId_example"; // String | 
        String actionType = "REGISTERED"; // String | 
        String comment = "comment_example"; // String | 
        try {
            ServiceBundle result = apiInstance.auditService(prefix, suffix, catalogueId, actionType, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#auditService");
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

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## changeProvider1

> changeProvider1(resourceId, newProvider, comment)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String resourceId = "resourceId_example"; // String | 
        String newProvider = "newProvider_example"; // String | 
        String comment = "comment_example"; // String | 
        try {
            apiInstance.changeProvider1(resourceId, newProvider, comment);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#changeProvider1");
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
| **resourceId** | **String**|  | |
| **newProvider** | **String**|  | |
| **comment** | **String**|  | [optional] |

### Return type

null (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## deleteBundle

> ServiceBundle deleteBundle(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.deleteBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#deleteBundle");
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

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getAllBundles

> PagingServiceBundle getAllBundles(keyword, from, quantity, sort, order, catalogue)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingServiceBundle result = apiInstance.getAllBundles(keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#getAllBundles");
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
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |
| **catalogue** | **String**| Catalogue ID | [optional] |

### Return type

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getAllServicesForAdminPage

> PagingServiceBundle getAllServicesForAdminPage(suspended, keyword, from, quantity, sort, order, catalogue)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        Boolean suspended = false; // Boolean | Suspended
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingServiceBundle result = apiInstance.getAllServicesForAdminPage(suspended, keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#getAllServicesForAdminPage");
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

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getRandomResources1

> PagingServiceBundle getRandomResources1(quantity)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String quantity = "quantity_example"; // String | Quantity to be fetched
        try {
            PagingServiceBundle result = apiInstance.getRandomResources1(quantity);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#getRandomResources1");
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
| **quantity** | **String**| Quantity to be fetched | [optional] |

### Return type

[**PagingServiceBundle**](PagingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## pendingTemplates1

> BrowsingService pendingTemplates1()



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        try {
            BrowsingService result = apiInstance.pendingTemplates1();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#pendingTemplates1");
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

[**BrowsingService**](BrowsingService.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## sendEmailNotificationsToProvidersWithOutdatedResources1

> sendEmailNotificationsToProvidersWithOutdatedResources1(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            apiInstance.sendEmailNotificationsToProvidersWithOutdatedResources1(prefix, suffix);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#sendEmailNotificationsToProvidersWithOutdatedResources1");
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

null (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: Not defined


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## suspendService

> ServiceBundle suspendService(serviceId, catalogueId, suspend)

Suspends a specific Service.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String serviceId = "serviceId_example"; // String | 
        String catalogueId = "catalogueId_example"; // String | 
        Boolean suspend = true; // Boolean | 
        try {
            ServiceBundle result = apiInstance.suspendService(serviceId, catalogueId, suspend);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#suspendService");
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
| **serviceId** | **String**|  | |
| **catalogueId** | **String**|  | |
| **suspend** | **Boolean**|  | |

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## updateBundle

> ServiceBundle updateBundle(serviceBundle)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        ServiceBundle serviceBundle = new ServiceBundle(); // ServiceBundle | 
        try {
            ServiceBundle result = apiInstance.updateBundle(serviceBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#updateBundle");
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
| **serviceBundle** | [**ServiceBundle**](ServiceBundle.md)|  | |

### Return type

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## verifyResource

> ServiceBundle verifyResource(prefix, suffix, active, status)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceAdminApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceAdminApi apiInstance = new ServiceAdminApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        String status = "status_example"; // String | 
        try {
            ServiceBundle result = apiInstance.verifyResource(prefix, suffix, active, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceAdminApi#verifyResource");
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

[**ServiceBundle**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |

