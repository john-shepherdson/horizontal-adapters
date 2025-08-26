# service_registry_python_client_full.ServiceApi

All URIs are relative to *https://providers.sandbox.eosc-beyond.eu/api*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add_bulk2**](ServiceApi.md#add_bulk2) | **POST** /service/addBulk | 
[**add_bundle**](ServiceApi.md#add_bundle) | **POST** /service/bundle | 
[**add_draft_service**](ServiceApi.md#add_draft_service) | **POST** /service/draft | 
[**add_service**](ServiceApi.md#add_service) | **POST** /service | Creates a new Resource.
[**audit_service**](ServiceApi.md#audit_service) | **PATCH** /service/auditResource/{prefix}/{suffix} | 
[**change_provider1**](ServiceApi.md#change_provider1) | **POST** /service/changeProvider | 
[**delete2**](ServiceApi.md#delete2) | **DELETE** /service/{prefix}/{suffix} | 
[**delete_bundle**](ServiceApi.md#delete_bundle) | **DELETE** /service/bundle/{prefix}/{suffix} | 
[**delete_draft_service**](ServiceApi.md#delete_draft_service) | **DELETE** /service/draft/{prefix}/{suffix} | 
[**get_all_bundles**](ServiceApi.md#get_all_bundles) | **GET** /service/bundle/all | 
[**get_all_services**](ServiceApi.md#get_all_services) | **GET** /service/all | Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.
[**get_all_services_for_admin_page**](ServiceApi.md#get_all_services_for_admin_page) | **GET** /service/adminPage/all | 
[**get_bundle**](ServiceApi.md#get_bundle) | **GET** /service/bundle/{prefix}/{suffix} | 
[**get_draft_service**](ServiceApi.md#get_draft_service) | **GET** /service/draft/{prefix}/{suffix} | 
[**get_draft_services**](ServiceApi.md#get_draft_services) | **GET** /service/draft/byProvider/{prefix}/{suffix} | 
[**get_inactive_services**](ServiceApi.md#get_inactive_services) | **GET** /service/inactive/all | 
[**get_my_draft_services**](ServiceApi.md#get_my_draft_services) | **GET** /service/draft/getMyDraftServices | 
[**get_my_services**](ServiceApi.md#get_my_services) | **GET** /service/getMyServices | 
[**get_random_resources1**](ServiceApi.md#get_random_resources1) | **GET** /service/randomResources | 
[**get_service**](ServiceApi.md#get_service) | **GET** /service/{prefix}/{suffix} | Get the most current version of a specific Resource, providing the Resource id.
[**get_services_by**](ServiceApi.md#get_services_by) | **GET** /service/by/{field} | Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
[**get_services_by_catalogue**](ServiceApi.md#get_services_by_catalogue) | **GET** /service/byCatalogue/{id} | 
[**get_services_by_provider**](ServiceApi.md#get_services_by_provider) | **GET** /service/byProvider/{prefix}/{suffix} | 
[**get_shared_resources1**](ServiceApi.md#get_shared_resources1) | **GET** /service/getSharedResources/{prefix}/{suffix} | 
[**get_some_services**](ServiceApi.md#get_some_services) | **GET** /service/ids | Get a list of Resources based on a set of ids.
[**logging_info_history1**](ServiceApi.md#logging_info_history1) | **GET** /service/loggingInfoHistory/{prefix}/{suffix} | 
[**pending_templates1**](ServiceApi.md#pending_templates1) | **GET** /service/pending/all | 
[**send_email_notifications_to_providers_with_outdated_resources1**](ServiceApi.md#send_email_notifications_to_providers_with_outdated_resources1) | **GET** /service/sendEmailForOutdatedResource/{prefix}/{suffix} | 
[**set_active1**](ServiceApi.md#set_active1) | **PATCH** /service/publish/{prefix}/{suffix} | 
[**suspend_service**](ServiceApi.md#suspend_service) | **PUT** /service/suspend | Suspends a specific Service.
[**transform_service**](ServiceApi.md#transform_service) | **PUT** /service/draft/transform | 
[**update_bundle**](ServiceApi.md#update_bundle) | **PUT** /service/bundle | 
[**update_draft_service**](ServiceApi.md#update_draft_service) | **PUT** /service/draft | 
[**update_service**](ServiceApi.md#update_service) | **PUT** /service | Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
[**validate2**](ServiceApi.md#validate2) | **POST** /service/validate | Validates the Service without actually changing the repository.
[**verify_resource**](ServiceApi.md#verify_resource) | **PATCH** /service/verifyResource/{prefix}/{suffix} | 


# **add_bulk2**
> add_bulk2(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service_bundle = [service_registry_python_client_full.ServiceBundle()] # List[ServiceBundle] | 

    try:
        api_instance.add_bulk2(service_bundle)
    except Exception as e:
        print("Exception when calling ServiceApi->add_bulk2: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**List[ServiceBundle]**](ServiceBundle.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_bundle**
> ServiceBundle add_bundle(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service_bundle = service_registry_python_client_full.ServiceBundle() # ServiceBundle | 

    try:
        api_response = api_instance.add_bundle(service_bundle)
        print("The response of ServiceApi->add_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->add_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**ServiceBundle**](ServiceBundle.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_draft_service**
> Service add_draft_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 

    try:
        api_response = api_instance.add_draft_service(service)
        print("The response of ServiceApi->add_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->add_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **add_service**
> Service add_service(service)

Creates a new Resource.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 

    try:
        # Creates a new Resource.
        api_response = api_instance.add_service(service)
        print("The response of ServiceApi->add_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->add_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **audit_service**
> ServiceBundle audit_service(prefix, suffix, catalogue_id, action_type, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'catalogue_id_example' # str | 
    action_type = 'action_type_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_response = api_instance.audit_service(prefix, suffix, catalogue_id, action_type, comment=comment)
        print("The response of ServiceApi->audit_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->audit_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **catalogue_id** | **str**|  | 
 **action_type** | **str**|  | 
 **comment** | **str**|  | [optional] 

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

# **change_provider1**
> change_provider1(resource_id, new_provider, comment=comment)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    resource_id = 'resource_id_example' # str | 
    new_provider = 'new_provider_example' # str | 
    comment = 'comment_example' # str |  (optional)

    try:
        api_instance.change_provider1(resource_id, new_provider, comment=comment)
    except Exception as e:
        print("Exception when calling ServiceApi->change_provider1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **resource_id** | **str**|  | 
 **new_provider** | **str**|  | 
 **comment** | **str**|  | [optional] 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **delete2**
> ServiceBundle delete2(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete2(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceApi->delete2:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->delete2: %s\n" % e)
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

# **delete_bundle**
> ServiceBundle delete_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.delete_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceApi->delete_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->delete_bundle: %s\n" % e)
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

# **delete_draft_service**
> Service delete_draft_service(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.delete_draft_service(prefix, suffix)
        print("The response of ServiceApi->delete_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->delete_draft_service: %s\n" % e)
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

# **get_all_bundles**
> PagingServiceBundle get_all_bundles(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_all_bundles(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceApi->get_all_bundles:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_all_bundles: %s\n" % e)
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

# **get_all_services**
> PagingService get_all_services(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

Filter a list of Resources based on a set of filters or get a list of all Resources in the Catalogue.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service import PagingService
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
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
        print("The response of ServiceApi->get_all_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_all_services: %s\n" % e)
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

# **get_all_services_for_admin_page**
> PagingServiceBundle get_all_services_for_admin_page(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    suspended = False # bool | Suspended (optional) (default to False)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_all_services_for_admin_page(suspended=suspended, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceApi->get_all_services_for_admin_page:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_all_services_for_admin_page: %s\n" % e)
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

# **get_bundle**
> ServiceBundle get_bundle(prefix, suffix, catalogue_id=catalogue_id)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.get_bundle(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceApi->get_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_bundle: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_response = api_instance.get_draft_service(prefix, suffix)
        print("The response of ServiceApi->get_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_draft_service: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.browsing_service_bundle import BrowsingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_draft_services(prefix, suffix, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceApi->get_draft_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_draft_services: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service import PagingService
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)
    catalogue = 'catalogue_example' # str | Catalogue ID (optional)

    try:
        api_response = api_instance.get_inactive_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order, catalogue=catalogue)
        print("The response of ServiceApi->get_inactive_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_inactive_services: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)

    try:
        api_response = api_instance.get_my_draft_services()
        print("The response of ServiceApi->get_my_draft_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_my_draft_services: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.browsing_service_bundle import BrowsingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_my_services(keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceApi->get_my_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_my_services: %s\n" % e)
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

# **get_random_resources1**
> PagingServiceBundle get_random_resources1(quantity=quantity)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    quantity = 'quantity_example' # str | Quantity to be fetched (optional)

    try:
        api_response = api_instance.get_random_resources1(quantity=quantity)
        print("The response of ServiceApi->get_random_resources1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_random_resources1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **quantity** | **str**| Quantity to be fetched | [optional] 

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

# **get_service**
> Service get_service(prefix, suffix, catalogue_id=catalogue_id)

Get the most current version of a specific Resource, providing the Resource id.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        # Get the most current version of a specific Resource, providing the Resource id.
        api_response = api_instance.get_service(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceApi->get_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_service: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    var_field = 'var_field_example' # str | 

    try:
        # Get all Resources in the catalogue organized by an attribute, e.g. get Resources organized in categories.
        api_response = api_instance.get_services_by(var_field)
        print("The response of ServiceApi->get_services_by:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_services_by: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    id = 'id_example' # str | 
    keyword = 'keyword_example' # str | Keyword to refine the search (optional)
    var_from = '0' # str | Starting index in the result set (optional) (default to '0')
    quantity = '10' # str | Quantity to be fetched (optional) (default to '10')
    sort = 'sort_example' # str | Field to use for sorting (optional)
    order = asc # str | Order of results (optional) (default to asc)

    try:
        api_response = api_instance.get_services_by_catalogue(id, keyword=keyword, var_from=var_from, quantity=quantity, sort=sort, order=order)
        print("The response of ServiceApi->get_services_by_catalogue:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_services_by_catalogue: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_service_bundle import PagingServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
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
        print("The response of ServiceApi->get_services_by_provider:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_services_by_provider: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_object import PagingObject
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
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
        print("The response of ServiceApi->get_shared_resources1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_shared_resources1: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    ids = ['ids_example'] # List[str] | 

    try:
        # Get a list of Resources based on a set of ids.
        api_response = api_instance.get_some_services(ids)
        print("The response of ServiceApi->get_some_services:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->get_some_services: %s\n" % e)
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
import service_registry_python_client_full
from service_registry_python_client_full.models.paging_logging_info import PagingLoggingInfo
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    catalogue_id = 'eosc' # str |  (optional) (default to 'eosc')

    try:
        api_response = api_instance.logging_info_history1(prefix, suffix, catalogue_id=catalogue_id)
        print("The response of ServiceApi->logging_info_history1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->logging_info_history1: %s\n" % e)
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

# **pending_templates1**
> BrowsingService pending_templates1()

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.browsing_service import BrowsingService
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)

    try:
        api_response = api_instance.pending_templates1()
        print("The response of ServiceApi->pending_templates1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->pending_templates1: %s\n" % e)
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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **send_email_notifications_to_providers_with_outdated_resources1**
> send_email_notifications_to_providers_with_outdated_resources1(prefix, suffix)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'

    try:
        api_instance.send_email_notifications_to_providers_with_outdated_resources1(prefix, suffix)
    except Exception as e:
        print("Exception when calling ServiceApi->send_email_notifications_to_providers_with_outdated_resources1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **set_active1**
> ServiceBundle set_active1(prefix, suffix, active)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool | 

    try:
        api_response = api_instance.set_active1(prefix, suffix, active)
        print("The response of ServiceApi->set_active1:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->set_active1: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | 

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

# **suspend_service**
> ServiceBundle suspend_service(service_id, catalogue_id, suspend)

Suspends a specific Service.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service_id = 'service_id_example' # str | 
    catalogue_id = 'catalogue_id_example' # str | 
    suspend = True # bool | 

    try:
        # Suspends a specific Service.
        api_response = api_instance.suspend_service(service_id, catalogue_id, suspend)
        print("The response of ServiceApi->suspend_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->suspend_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_id** | **str**|  | 
 **catalogue_id** | **str**|  | 
 **suspend** | **bool**|  | 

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

# **transform_service**
> Service transform_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 

    try:
        api_response = api_instance.transform_service(service)
        print("The response of ServiceApi->transform_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->transform_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_bundle**
> ServiceBundle update_bundle(service_bundle)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service_bundle = service_registry_python_client_full.ServiceBundle() # ServiceBundle | 

    try:
        api_response = api_instance.update_bundle(service_bundle)
        print("The response of ServiceApi->update_bundle:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->update_bundle: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service_bundle** | [**ServiceBundle**](ServiceBundle.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_draft_service**
> Service update_draft_service(service)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 

    try:
        api_response = api_instance.update_draft_service(service)
        print("The response of ServiceApi->update_draft_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->update_draft_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **update_service**
> Service update_service(service, comment=comment)

Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 
    comment = 'comment_example' # str |  (optional)

    try:
        # Updates the Resource assigned the given id with the given Resource, keeping a version of revisions.
        api_response = api_instance.update_service(service, comment=comment)
        print("The response of ServiceApi->update_service:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->update_service: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 
 **comment** | **str**|  | [optional] 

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
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **validate2**
> validate2(service)

Validates the Service without actually changing the repository.

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service import Service
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    service = service_registry_python_client_full.Service() # Service | 

    try:
        # Validates the Service without actually changing the repository.
        api_instance.validate2(service)
    except Exception as e:
        print("Exception when calling ServiceApi->validate2: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **service** | [**Service**](Service.md)|  | 

### Return type

void (empty response body)

### Authorization

[bearer-key](../README.md#bearer-key)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **verify_resource**
> ServiceBundle verify_resource(prefix, suffix, active=active, status=status)

### Example

* Bearer (JWT) Authentication (bearer-key):

```python
import service_registry_python_client_full
from service_registry_python_client_full.models.service_bundle import ServiceBundle
from service_registry_python_client_full.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://providers.sandbox.eosc-beyond.eu/api
# See configuration.py for a list of all supported configuration parameters.
configuration = service_registry_python_client_full.Configuration(
    host = "https://providers.sandbox.eosc-beyond.eu/api"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure Bearer authorization (JWT): bearer-key
configuration = service_registry_python_client_full.Configuration(
    access_token = os.environ["BEARER_TOKEN"]
)

# Enter a context with an instance of the API client
with service_registry_python_client_full.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = service_registry_python_client_full.ServiceApi(api_client)
    prefix = 'prefix_example' # str | The left part of the ID before the '/'
    suffix = 'suffix_example' # str | The right part of the ID after the '/'
    active = True # bool |  (optional)
    status = 'status_example' # str |  (optional)

    try:
        api_response = api_instance.verify_resource(prefix, suffix, active=active, status=status)
        print("The response of ServiceApi->verify_resource:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling ServiceApi->verify_resource: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **prefix** | **str**| The left part of the ID before the &#39;/&#39; | 
 **suffix** | **str**| The right part of the ID after the &#39;/&#39; | 
 **active** | **bool**|  | [optional] 
 **status** | **str**|  | [optional] 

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

