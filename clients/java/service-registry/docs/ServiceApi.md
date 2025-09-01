# ServiceApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**addBulk2**](ServiceApi.md#addBulk2) | **POST** /service/addBulk |  |
| [**addBundle**](ServiceApi.md#addBundle) | **POST** /service/bundle |  |
| [**addDraftService**](ServiceApi.md#addDraftService) | **POST** /service/draft |  |
| [**addService**](ServiceApi.md#addService) | **POST** /service | Creates a new Resource. |
| [**auditService**](ServiceApi.md#auditService) | **PATCH** /service/auditResource/{prefix}/{suffix} |  |
| [**changeProvider1**](ServiceApi.md#changeProvider1) | **POST** /service/changeProvider |  |
| [**delete2**](ServiceApi.md#delete2) | **DELETE** /service/{prefix}/{suffix} |  |
| [**deleteBundle**](ServiceApi.md#deleteBundle) | **DELETE** /service/bundle/{prefix}/{suffix} |  |
| [**deleteDraftService**](ServiceApi.md#deleteDraftService) | **DELETE** /service/draft/{prefix}/{suffix} |  |
| [**getAllBundles**](ServiceApi.md#getAllBundles) | **GET** /service/bundle/all |  |
| [**getAllServices**](ServiceApi.md#getAllServices) | **GET** /service/all | Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue. |
| [**getAllServicesForAdminPage**](ServiceApi.md#getAllServicesForAdminPage) | **GET** /service/adminPage/all |  |
| [**getBundle**](ServiceApi.md#getBundle) | **GET** /service/bundle/{prefix}/{suffix} |  |
| [**getDraftService**](ServiceApi.md#getDraftService) | **GET** /service/draft/{prefix}/{suffix} |  |
| [**getDraftServices**](ServiceApi.md#getDraftServices) | **GET** /service/draft/byProvider/{prefix}/{suffix} |  |
| [**getInactiveServices**](ServiceApi.md#getInactiveServices) | **GET** /service/inactive/all |  |
| [**getMyDraftServices**](ServiceApi.md#getMyDraftServices) | **GET** /service/draft/getMyDraftServices |  |
| [**getMyServices**](ServiceApi.md#getMyServices) | **GET** /service/getMyServices |  |
| [**getRandomResources1**](ServiceApi.md#getRandomResources1) | **GET** /service/randomResources |  |
| [**getService**](ServiceApi.md#getService) | **GET** /service/{prefix}/{suffix} | Get the most current version of a specific Resource, providing the Resource id. |
| [**getServicesBy**](ServiceApi.md#getServicesBy) | **GET** /service/by/{field} | Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories. |
| [**getServicesByCatalogue**](ServiceApi.md#getServicesByCatalogue) | **GET** /service/byCatalogue/{id} |  |
| [**getServicesByProvider**](ServiceApi.md#getServicesByProvider) | **GET** /service/byProvider/{prefix}/{suffix} |  |
| [**getSharedResources1**](ServiceApi.md#getSharedResources1) | **GET** /service/getSharedResources/{prefix}/{suffix} |  |
| [**getSomeServices**](ServiceApi.md#getSomeServices) | **GET** /service/ids | Get a list of Resources based on a set of ids. |
| [**loggingInfoHistory1**](ServiceApi.md#loggingInfoHistory1) | **GET** /service/loggingInfoHistory/{prefix}/{suffix} |  |
| [**pendingTemplates1**](ServiceApi.md#pendingTemplates1) | **GET** /service/pending/all |  |
| [**sendEmailNotificationsToProvidersWithOutdatedResources1**](ServiceApi.md#sendEmailNotificationsToProvidersWithOutdatedResources1) | **GET** /service/sendEmailForOutdatedResource/{prefix}/{suffix} |  |
| [**setActive1**](ServiceApi.md#setActive1) | **PATCH** /service/publish/{prefix}/{suffix} |  |
| [**suspendService**](ServiceApi.md#suspendService) | **PUT** /service/suspend | Suspends a specific Service. |
| [**transformService**](ServiceApi.md#transformService) | **PUT** /service/draft/transform |  |
| [**updateBundle**](ServiceApi.md#updateBundle) | **PUT** /service/bundle |  |
| [**updateDraftService**](ServiceApi.md#updateDraftService) | **PUT** /service/draft |  |
| [**updateService**](ServiceApi.md#updateService) | **PUT** /service | Updates the Resource assigned the given id with the given Resource, keeping a version of revisions. |
| [**validate2**](ServiceApi.md#validate2) | **POST** /service/validate | Validates the Service without actually changing the repository. |
| [**verifyResource**](ServiceApi.md#verifyResource) | **PATCH** /service/verifyResource/{prefix}/{suffix} |  |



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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        List<ServiceBundle> serviceBundle = Arrays.asList(); // List<ServiceBundle> | 
        try {
            apiInstance.addBulk2(serviceBundle);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#addBulk2");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        ServiceBundle serviceBundle = new ServiceBundle(); // ServiceBundle | 
        try {
            ServiceBundle result = apiInstance.addBundle(serviceBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#addBundle");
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


## addDraftService

> Service addDraftService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.addDraftService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#addDraftService");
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
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## addService

> Service addService(service)

Creates a new Resource.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.addService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#addService");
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
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "catalogueId_example"; // String | 
        String actionType = "REGISTERED"; // String | 
        String comment = "comment_example"; // String | 
        try {
            ServiceBundle result = apiInstance.auditService(prefix, suffix, catalogueId, actionType, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#auditService");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String resourceId = "resourceId_example"; // String | 
        String newProvider = "newProvider_example"; // String | 
        String comment = "comment_example"; // String | 
        try {
            apiInstance.changeProvider1(resourceId, newProvider, comment);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#changeProvider1");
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


## delete2

> ServiceBundle delete2(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.delete2(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#delete2");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.deleteBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#deleteBundle");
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


## deleteDraftService

> Service deleteDraftService(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            Service result = apiInstance.deleteDraftService(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#deleteDraftService");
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

[**Service**](Service.md)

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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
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
            System.err.println("Exception when calling ServiceApi#getAllBundles");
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


## getAllServices

> PagingService getAllServices(suspended, keyword, from, quantity, sort, order, catalogue)

Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Boolean suspended = false; // Boolean | Suspended
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingService result = apiInstance.getAllServices(suspended, keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getAllServices");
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

[**PagingService**](PagingService.md)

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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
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
            System.err.println("Exception when calling ServiceApi#getAllServicesForAdminPage");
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


## getBundle

> ServiceBundle getBundle(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.getBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getBundle");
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


## getDraftService

> Service getDraftService(prefix, suffix)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            Service result = apiInstance.getDraftService(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getDraftService");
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

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getDraftServices

> BrowsingServiceBundle getDraftServices(prefix, suffix, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            BrowsingServiceBundle result = apiInstance.getDraftServices(prefix, suffix, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getDraftServices");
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
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |

### Return type

[**BrowsingServiceBundle**](BrowsingServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getInactiveServices

> PagingService getInactiveServices(keyword, from, quantity, sort, order, catalogue)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        String catalogue = "catalogue_example"; // String | Catalogue ID
        try {
            PagingService result = apiInstance.getInactiveServices(keyword, from, quantity, sort, order, catalogue);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getInactiveServices");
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

[**PagingService**](PagingService.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getMyDraftServices

> List&lt;ServiceBundle&gt; getMyDraftServices()



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        try {
            List<ServiceBundle> result = apiInstance.getMyDraftServices();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getMyDraftServices");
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

[**List&lt;ServiceBundle&gt;**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getMyServices

> BrowsingServiceBundle getMyServices(params, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        MultiValueMapStringObject params = new HashMap(); // MultiValueMapStringObject | 
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            BrowsingServiceBundle result = apiInstance.getMyServices(params, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getMyServices");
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
| **params** | [**MultiValueMapStringObject**](List&lt;Object&gt;.md)|  | |
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |

### Return type

[**BrowsingServiceBundle**](BrowsingServiceBundle.md)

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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String quantity = "quantity_example"; // String | Quantity to be fetched
        try {
            PagingServiceBundle result = apiInstance.getRandomResources1(quantity);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getRandomResources1");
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


## getService

> Service getService(prefix, suffix, catalogueId)

Get the most current version of a specific Resource, providing the Resource id.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            Service result = apiInstance.getService(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getService");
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

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getServicesBy

> Map&lt;String, List&lt;Service&gt;&gt; getServicesBy(field)

Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String field = "ID"; // String | 
        try {
            Map<String, List<Service>> result = apiInstance.getServicesBy(field);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getServicesBy");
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
| **field** | **String**|  | [enum: ID, ABBREVIATION, NAME, NODE, RESOURCE_ORGANISATION, RESOURCE_PROVIDERS, WEBPAGE, ALTERNATIVE_IDENTIFIERS, DESCRIPTION, TAGLINE, LOGO, MULTIMEDIA, USE_CASES, SCIENTIFIC_DOMAINS, CATEGORIES, TARGET_USERS, ACCESS_TYPES, ACCESS_MODES, TAGS, HORIZONTAL_SERVICE, SERVICE_CATEGORIES, MARKETPLACE_LOCATIONS, GEOGRAPHICAL_AVAILABILITIES, LANGUAGE_AVAILABILITIES, RESOURCE_GEOGRAPHIC_LOCATIONS, MAIN_CONTACT, PUBLIC_CONTACTS, HELPDESK_EMAIL, SECURITY_CONTACT_EMAILS, TRL, LIFE_CYCLE_STATUS, CERTIFICATIONS, STANDARDS, OPEN_SOURCE_TECHNOLOGIES, VERSION, LAST_UPDATE, CHANGE_LOG, REQUIRED_RESOURCES, RELATED_RESOURCES, RELATED_PLATFORMS, CATALOGUE_ID, FUNDING_BODY, FUNDING_PROGRAMS, GRANT_PROJECT_NAMES, HELPDESK_PAGE, USER_MANUAL, TERMS_OF_USE, PRIVACY_POLICY, ACCESS_POLICY, RESOURCE_LEVEL, TRAINING_INFORMATION, STATUS_MONITORING, MAINTENANCE, ORDER_TYPE, ORDER, PAYMENT_MODEL, PRICING] |

### Return type

[**Map&lt;String, List&lt;Service&gt;&gt;**](List.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getServicesByCatalogue

> PagingServiceBundle getServicesByCatalogue(id, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String id = "id_example"; // String | 
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            PagingServiceBundle result = apiInstance.getServicesByCatalogue(id, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getServicesByCatalogue");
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
| **id** | **String**|  | |
| **keyword** | **String**| Keyword to refine the search | [optional] |
| **from** | **String**| Starting index in the result set | [optional] [default to 0] |
| **quantity** | **String**| Quantity to be fetched | [optional] [default to 10] |
| **sort** | **String**| Field to use for sorting | [optional] |
| **order** | **String**| Order of results | [optional] [default to asc] [enum: asc, desc] |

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


## getServicesByProvider

> PagingServiceBundle getServicesByProvider(prefix, suffix, catalogueId, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            PagingServiceBundle result = apiInstance.getServicesByProvider(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getServicesByProvider");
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


## getSharedResources1

> PagingObject getSharedResources1(prefix, suffix, catalogueId, keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            PagingObject result = apiInstance.getSharedResources1(prefix, suffix, catalogueId, keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getSharedResources1");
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

[**PagingObject**](PagingObject.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## getSomeServices

> List&lt;Service&gt; getSomeServices(ids)

Get a list of Resources based on a set of ids.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        List<String> ids = Arrays.asList(); // List<String> | 
        try {
            List<Service> result = apiInstance.getSomeServices(ids);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#getSomeServices");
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
| **ids** | [**List&lt;String&gt;**](String.md)|  | |

### Return type

[**List&lt;Service&gt;**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## loggingInfoHistory1

> PagingLoggingInfo loggingInfoHistory1(prefix, suffix, catalogueId)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            PagingLoggingInfo result = apiInstance.loggingInfoHistory1(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#loggingInfoHistory1");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        try {
            BrowsingService result = apiInstance.pendingTemplates1();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#pendingTemplates1");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            apiInstance.sendEmailNotificationsToProvidersWithOutdatedResources1(prefix, suffix);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#sendEmailNotificationsToProvidersWithOutdatedResources1");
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


## setActive1

> ServiceBundle setActive1(prefix, suffix, active)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        try {
            ServiceBundle result = apiInstance.setActive1(prefix, suffix, active);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#setActive1");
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String serviceId = "serviceId_example"; // String | 
        String catalogueId = "catalogueId_example"; // String | 
        Boolean suspend = true; // Boolean | 
        try {
            ServiceBundle result = apiInstance.suspendService(serviceId, catalogueId, suspend);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#suspendService");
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


## transformService

> Service transformService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.transformService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#transformService");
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
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        ServiceBundle serviceBundle = new ServiceBundle(); // ServiceBundle | 
        try {
            ServiceBundle result = apiInstance.updateBundle(serviceBundle);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#updateBundle");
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


## updateDraftService

> Service updateDraftService(service)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            Service result = apiInstance.updateDraftService(service);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#updateDraftService");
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
| **service** | [**Service**](Service.md)|  | |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## updateService

> Service updateService(service, comment)

Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        String comment = "comment_example"; // String | 
        try {
            Service result = apiInstance.updateService(service, comment);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#updateService");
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
| **service** | [**Service**](Service.md)|  | |
| **comment** | **String**|  | [optional] |

### Return type

[**Service**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json


### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |


## validate2

> validate2(service)

Validates the Service without actually changing the repository.

### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        Service service = new Service(); // Service | 
        try {
            apiInstance.validate2(service);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#validate2");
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
| **service** | [**Service**](Service.md)|  | |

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
import org.openapitools.client.api.ServiceApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceApi apiInstance = new ServiceApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        Boolean active = true; // Boolean | 
        String status = "status_example"; // String | 
        try {
            ServiceBundle result = apiInstance.verifyResource(prefix, suffix, active, status);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceApi#verifyResource");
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

