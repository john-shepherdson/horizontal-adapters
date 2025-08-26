# Service


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**id** | **str** |  | [optional] 
**abbreviation** | **str** |  | 
**name** | **str** |  | 
**node** | **str** |  | [optional] 
**resource_organisation** | **str** |  | 
**resource_providers** | **List[str]** |  | [optional] 
**webpage** | **str** |  | 
**alternative_identifiers** | [**List[AlternativeIdentifier]**](AlternativeIdentifier.md) |  | [optional] 
**description** | **str** |  | 
**tagline** | **str** |  | 
**logo** | **str** |  | 
**multimedia** | [**List[MultimediaPair]**](MultimediaPair.md) |  | [optional] 
**use_cases** | [**List[UseCasesPair]**](UseCasesPair.md) |  | [optional] 
**scientific_domains** | [**List[ServiceProviderDomain]**](ServiceProviderDomain.md) |  | 
**categories** | [**List[ServiceCategory]**](ServiceCategory.md) |  | 
**target_users** | **List[str]** |  | 
**access_types** | **List[str]** |  | [optional] 
**access_modes** | **List[str]** |  | [optional] 
**tags** | **List[str]** |  | [optional] 
**horizontal_service** | **bool** |  | [optional] 
**service_categories** | **List[str]** |  | [optional] 
**marketplace_locations** | **List[str]** |  | [optional] 
**geographical_availabilities** | **List[str]** |  | 
**language_availabilities** | **List[str]** |  | 
**resource_geographic_locations** | **List[str]** |  | [optional] 
**main_contact** | [**ServiceMainContact**](ServiceMainContact.md) |  | 
**public_contacts** | [**List[ServicePublicContact]**](ServicePublicContact.md) |  | 
**helpdesk_email** | **str** |  | 
**security_contact_email** | **str** |  | 
**trl** | **str** |  | 
**life_cycle_status** | **str** |  | [optional] 
**certifications** | **List[str]** |  | [optional] 
**standards** | **List[str]** |  | [optional] 
**open_source_technologies** | **List[str]** |  | [optional] 
**version** | **str** |  | [optional] 
**last_update** | **datetime** |  | [optional] 
**change_log** | **List[str]** |  | [optional] 
**required_resources** | **List[str]** |  | [optional] 
**related_resources** | **List[str]** |  | [optional] 
**related_platforms** | **List[str]** |  | [optional] 
**catalogue_id** | **str** |  | 
**funding_body** | **List[str]** |  | [optional] 
**funding_programs** | **List[str]** |  | [optional] 
**grant_project_names** | **List[str]** |  | [optional] 
**helpdesk_page** | **str** |  | [optional] 
**user_manual** | **str** |  | [optional] 
**terms_of_use** | **str** |  | 
**privacy_policy** | **str** |  | 
**access_policy** | **str** |  | [optional] 
**resource_level** | **str** |  | [optional] 
**training_information** | **str** |  | [optional] 
**status_monitoring** | **str** |  | [optional] 
**maintenance** | **str** |  | [optional] 
**order_type** | **str** |  | 
**order** | **str** |  | [optional] 
**payment_model** | **str** |  | [optional] 
**pricing** | **str** |  | [optional] 

## Example

```python
from interoperability_registry_python_client_write.models.service import Service

# TODO update the JSON string below
json = "{}"
# create an instance of Service from a JSON string
service_instance = Service.from_json(json)
# print the JSON string representation of the object
print(Service.to_json())

# convert the object into a dict
service_dict = service_instance.to_dict()
# create an instance of Service from a dict
service_from_dict = Service.from_dict(service_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


