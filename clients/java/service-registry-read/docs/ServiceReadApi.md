# ServiceReadApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAllServices**](ServiceReadApi.md#getAllServices) | **GET** /service/all | Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue. |
| [**getBundle**](ServiceReadApi.md#getBundle) | **GET** /service/bundle/{prefix}/{suffix} |  |
| [**getDraftService**](ServiceReadApi.md#getDraftService) | **GET** /service/draft/{prefix}/{suffix} |  |
| [**getDraftServices**](ServiceReadApi.md#getDraftServices) | **GET** /service/draft/byProvider/{prefix}/{suffix} |  |
| [**getInactiveServices**](ServiceReadApi.md#getInactiveServices) | **GET** /service/inactive/all |  |
| [**getMyDraftServices**](ServiceReadApi.md#getMyDraftServices) | **GET** /service/draft/getMyDraftServices |  |
| [**getMyServices**](ServiceReadApi.md#getMyServices) | **GET** /service/getMyServices |  |
| [**getService**](ServiceReadApi.md#getService) | **GET** /service/{prefix}/{suffix} | Get the most current version of a specific Resource, providing the Resource id. |
| [**getServicesBy**](ServiceReadApi.md#getServicesBy) | **GET** /service/by/{field} | Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories. |
| [**getServicesByCatalogue**](ServiceReadApi.md#getServicesByCatalogue) | **GET** /service/byCatalogue/{id} |  |
| [**getServicesByProvider**](ServiceReadApi.md#getServicesByProvider) | **GET** /service/byProvider/{prefix}/{suffix} |  |
| [**getSharedResources1**](ServiceReadApi.md#getSharedResources1) | **GET** /service/getSharedResources/{prefix}/{suffix} |  |
| [**getSomeServices**](ServiceReadApi.md#getSomeServices) | **GET** /service/ids | Get a list of Resources based on a set of ids. |
| [**loggingInfoHistory1**](ServiceReadApi.md#loggingInfoHistory1) | **GET** /service/loggingInfoHistory/{prefix}/{suffix} |  |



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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getAllServices");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            ServiceBundle result = apiInstance.getBundle(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getBundle");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        try {
            Service result = apiInstance.getDraftService(prefix, suffix);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getDraftService");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getDraftServices");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getInactiveServices");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        try {
            List<ServiceBundle> result = apiInstance.getMyDraftServices();
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getMyDraftServices");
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

> BrowsingServiceBundle getMyServices(keyword, from, quantity, sort, order)



### Example

```java
// Import classes:
import org.openapitools.client.ApiClient;
import org.openapitools.client.ApiException;
import org.openapitools.client.Configuration;
import org.openapitools.client.auth.*;
import org.openapitools.client.models.*;
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String keyword = "keyword_example"; // String | Keyword to refine the search
        String from = "0"; // String | Starting index in the result set
        String quantity = "10"; // String | Quantity to be fetched
        String sort = "sort_example"; // String | Field to use for sorting
        String order = "asc"; // String | Order of results
        try {
            BrowsingServiceBundle result = apiInstance.getMyServices(keyword, from, quantity, sort, order);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getMyServices");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            Service result = apiInstance.getService(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getService");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String field = "ID"; // String | 
        try {
            Map<String, List<Service>> result = apiInstance.getServicesBy(field);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getServicesBy");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getServicesByCatalogue");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getServicesByProvider");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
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
            System.err.println("Exception when calling ServiceReadApi#getSharedResources1");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        List<String> ids = Arrays.asList(); // List<String> | 
        try {
            List<Service> result = apiInstance.getSomeServices(ids);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#getSomeServices");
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
import org.openapitools.client.api.ServiceReadApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://providers.sandbox.eosc-beyond.eu/api");
        
        // Configure HTTP bearer authorization: bearer-key
        HttpBearerAuth bearer-key = (HttpBearerAuth) defaultClient.getAuthentication("bearer-key");
        bearer-key.setBearerToken("BEARER TOKEN");

        ServiceReadApi apiInstance = new ServiceReadApi(defaultClient);
        String prefix = "prefix_example"; // String | The left part of the ID before the '/'
        String suffix = "suffix_example"; // String | The right part of the ID after the '/'
        String catalogueId = "eosc"; // String | 
        try {
            PagingLoggingInfo result = apiInstance.loggingInfoHistory1(prefix, suffix, catalogueId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ServiceReadApi#loggingInfoHistory1");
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

