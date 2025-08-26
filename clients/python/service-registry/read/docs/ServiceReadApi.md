# service_registry_python_client_read.ServiceReadApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_all_services**](ServiceReadApi.md#get_all_services) | **GET** /service/all | Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
[**get_bundle**](ServiceReadApi.md#get_bundle) | **GET** /service/bundle/{prefix}/{suffix} | 
[**get_draft_service**](ServiceReadApi.md#get_draft_service) | **GET** /service/draft/{prefix}/{suffix} | 
[**get_draft_services**](ServiceReadApi.md#get_draft_services) | **GET** /service/draft/byProvider/{prefix}/{suffix} | 
[**get_inactive_services**](ServiceReadApi.md#get_inactive_services) | **GET** /service/inactive/all | 
[**get_my_draft_services**](ServiceReadApi.md#get_my_draft_services) | **GET** /service/draft/getMyDraftServices | 
[**get_my_services**](ServiceReadApi.md#get_my_services) | **GET** /service/getMyServices | 
[**get_service**](ServiceReadApi.md#get_service) | **GET** /service/{prefix}/{suffix} | Get the most current version of a specific Resource, providing the Resource id.
[**get_services_by**](ServiceReadApi.md#get_services_by) | **GET** /service/by/{field} | Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
[**get_services_by_catalogue**](ServiceReadApi.md#get_services_by_catalogue) | **GET** /service/byCatalogue/{id} | 
[**get_services_by_provider**](ServiceReadApi.md#get_services_by_provider) | **GET** /service/byProvider/{prefix}/{suffix} | 
[**get_shared_resources1**](ServiceReadApi.md#get_shared_resources1) | **GET** /service/getSharedResources/{prefix}/{suffix} | 
[**get_some_services**](ServiceReadApi.md#get_some_services) | **GET** /service/ids | Get a list of Resources based on a set of ids.
[**logging_info_history1**](ServiceReadApi.md#logging_info_history1) | **GET** /service/loggingInfoHistory/{prefix}/{suffix} | 


# **get_all_services**
> PagingService get_all_services(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_service import PagingService
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        # Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
        api_response = api_instance.get_all_services(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceReadApi->get_all_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_all_services: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **suspended** | **bool**| Suspended | [optional] [default to False]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_bundle**
> ServiceBundle get_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service_bundle import ServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.get_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceReadApi->get_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_draft_service**
> Service get_draft_service(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service import Service
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.get_draft_service(prefix, suffix)
        print("The response of ServiceReadApi->get_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_draft_services**
> BrowsingServiceBundle get_draft_services(prefix, suffix, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.browsing_service_bundle import BrowsingServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_draft_services(prefix, suffix, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceReadApi->get_draft_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_draft_services: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_inactive_services**
> PagingService get_inactive_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_service import PagingService
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_inactive_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceReadApi->get_inactive_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_inactive_services: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]
 **catalogue** | **str**| Catalogue ID | [optional] 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_my_draft_services**
> List[ServiceBundle] get_my_draft_services()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service_bundle import ServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)

    try:
        api_response = api_instance.get_my_draft_services()
        print("The response of ServiceReadApi->get_my_draft_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_my_draft_services: %s\n" % e)
```



### Parameters

This endpoint does not need any parameter.

### Return type

[**List[ServiceBundle]**](ServiceBundle.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_my_services**
> BrowsingServiceBundle get_my_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.browsing_service_bundle import BrowsingServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_my_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceReadApi->get_my_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_my_services: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_service**
> Service get_service(prefix, suffix, catalogue_id=catalogue_id)

Get the most current version of a specific Resource, providing the Resource id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service import Service
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        # Get the most current version of a specific Resource, providing the Resource id.
        api_response = api_instance.get_service(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceReadApi->get_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_services_by**
> Dict[str, List[Service]] get_services_by(var_field)

Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service import Service
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    var_field = 'var_field_example' # str | 

    try:
        # Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
        api_response = api_instance.get_services_by(var_field)
        print("The response of ServiceReadApi->get_services_by:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_services_by: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **var_field** | **str**|  | 

### Return type

**Dict[str, List[Service]]**

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_services_by_catalogue**
> PagingServiceBundle get_services_by_catalogue(id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    id = 'id_example' # str | 
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_services_by_catalogue(id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceReadApi->get_services_by_catalogue:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_services_by_catalogue: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **id** | **str**|  | 
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_services_by_provider**
> PagingServiceBundle get_services_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_services_by_provider(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceReadApi->get_services_by_provider:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_services_by_provider: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_shared_resources1**
> PagingObject get_shared_resources1(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_object import PagingObject
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_shared_resources1(prefix, suffix, catalogue_id=catalogue_id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceReadApi->get_shared_resources1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_shared_resources1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]
 **keyword** | **str**| Keyword to refine the search | [optional] 
 **var_from** | **str**| Starting index in the result set | [optional] [default to &#39;0&#39;]
 **quantity** | **str**| Quantity to be fetched | [optional] [default to &#39;10&#39;]
 **sort** | **str**| Field to use for sorting | [optional] 
 **order** | **str**| Order of results | [optional] [default to asc]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **get_some_services**
> List[Service] get_some_services(ids)

Get a list of Resources based on a set of ids.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.service import Service
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    ids = ['ids_example'] # List[str] | 

    try:
        # Get a list of Resources based on a set of ids.
        api_response = api_instance.get_some_services(ids)
        print("The response of ServiceReadApi->get_some_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->get_some_services: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **ids** | [**List[str]**](str.md)|  | 

### Return type

[**List[Service]**](Service.md)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **logging_info_history1**
> PagingLoggingInfo logging_info_history1(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_read
from service_registry_python_client_read.models.paging_logging_info import PagingLoggingInfo
from service_registry_python_client_read.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_read.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_read.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_read.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_read.ServiceReadApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.logging_info_history1(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceReadApi->logging_info_history1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceReadApi->logging_info_history1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | [optional] [default to &#39;eosc&#39;]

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

