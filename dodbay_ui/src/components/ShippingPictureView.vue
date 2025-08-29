<template> 


    <div>
        <div class="row card-container">
            <div class="col shipping-card" v-for="shipping in shippings" :key="shipping.shippingId">
                <div class="shipping-info">
                
                         <div class="shipping-image">
                            <img :src="require('@/assets/a01.png')" alt="Shipping image" class="shipping-img" />
                        </div>

        		<div class="shipping-name"><a :href="'#shipping/' +  shipping.shippingId"  target="_blank" class="shipping-link">{{ shipping.shippingAddress }}</a></div>
		  	        		<div class="shipping-detail">{{ shipping.shippingStatus }}</div>
	        		<div class="shipping-detail">{{ shipping.deliveryDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        shippings: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.shipping-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.shipping-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.shipping-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.shipping-info {
    margin-top: 0px;
}

.shipping-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.shipping-details p {
    margin-top: 0px;
    text-align: left;
}

.shipping-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.shipping-image {
	height: 200px;

}

.shipping-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
